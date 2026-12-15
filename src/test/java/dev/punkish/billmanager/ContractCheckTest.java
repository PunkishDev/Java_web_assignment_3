package dev.punkish.billmanager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CONTRACT CHECK: please don't change this file.
 *
 * Your app is marked partly by running our own tests against it, so the class names,
 * method names and URLs in the brief must match exactly. This test checks them.
 *
 * Until you've written everything it fails with a list of what's missing, so you can
 * use it as a to-do list. When it passes, your names match the contract.
 *
 * It does NOT check view names or model attribute names: copy those carefully from the brief.
 */
class ContractCheckTest {

    private static final String BASE = "dev.punkish.billmanager.";

    private final List<String> problems = new ArrayList<>();

    @Test
    void appMatchesTheContract() {
        checkCompany();
        checkBill();
        checkRepositories();
        checkBillCalculator();
        checkControllers();

        StringBuilder report = new StringBuilder();
        report.append(problems.size()).append(" thing(s) don't match the contract yet:\n");
        for (String problem : problems) {
            report.append("  - ").append(problem).append('\n');
        }
        assertTrue(problems.isEmpty(), report.toString());
    }

    // ---------------------------------------------------------------- entities

    private void checkCompany() {
        Class<?> company = findClass("model.Company");
        if (company == null) return;
        requireEntity(company);
        requireField(company, "id", Long.class);
        requireField(company, "name", String.class);
        requireField(company, "accountNumber", String.class);
        requireGetterAndSetter(company, "Id", Long.class);
        requireGetterAndSetter(company, "Name", String.class);
        requireGetterAndSetter(company, "AccountNumber", String.class);
    }

    private void checkBill() {
        Class<?> bill = findClass("model.Bill");
        Class<?> company = loadQuietly("model.Company");
        if (bill == null) return;
        requireEntity(bill);
        requireField(bill, "id", Long.class);
        requireField(bill, "description", String.class);
        requireField(bill, "amount", BigDecimal.class);
        requireField(bill, "dueDate", LocalDate.class);
        requireField(bill, "paid", boolean.class);
        requireGetterAndSetter(bill, "Id", Long.class);
        requireGetterAndSetter(bill, "Description", String.class);
        requireGetterAndSetter(bill, "Amount", BigDecimal.class);
        requireGetterAndSetter(bill, "DueDate", LocalDate.class);
        requireMethod(bill, false, boolean.class, "isPaid");
        requireMethod(bill, false, void.class, "setPaid", boolean.class);
        if (company != null) {
            requireField(bill, "company", company);
            requireGetterAndSetter(bill, "Company", company);
        }
        requireMethod(bill, false, boolean.class, "isPastDue");
        requireMethod(bill, false, boolean.class, "isPastDueOn", LocalDate.class);
    }

    // ---------------------------------------------------------------- repositories

    private void checkRepositories() {
        Class<?> companyRepository = findClass("repository.CompanyRepository");
        if (companyRepository != null) {
            requireJpaRepository(companyRepository);
            requireMethod(companyRepository, false, List.class, "findAllByOrderByNameAsc");
        }

        Class<?> billRepository = findClass("repository.BillRepository");
        if (billRepository != null) {
            requireJpaRepository(billRepository);
            requireMethod(billRepository, false, List.class, "findByPaidFalseOrderByDueDateAsc");
            requireMethod(billRepository, false, List.class, "findByCompanyIdOrderByDueDateAsc", Long.class);
        }
    }

    // ---------------------------------------------------------------- calculator

    private void checkBillCalculator() {
        Class<?> calculator = findClass("service.BillCalculator");
        if (calculator == null) return;
        requireMethod(calculator, true, BigDecimal.class, "totalUnpaid", List.class);
        requireMethod(calculator, true, int.class, "countPastDue", List.class, LocalDate.class);
    }

    // ---------------------------------------------------------------- controllers

    private void checkControllers() {
        Class<?> companyRepository = loadQuietly("repository.CompanyRepository");
        Class<?> billRepository = loadQuietly("repository.BillRepository");

        Class<?> dashboard = findClass("controller.DashboardController");
        if (dashboard != null) {
            requireController(dashboard);
            requireUrl(dashboard, "GET", "/");
            requireOnlyDependsOn(dashboard, billRepository);
        }

        Class<?> companies = findClass("controller.CompanyController");
        if (companies != null) {
            requireController(companies);
            requireUrl(companies, "GET", "/companies");
            requireUrl(companies, "GET", "/companies/new");
            requireUrl(companies, "POST", "/companies");
            requireUrl(companies, "GET", "/companies/{id}");
            requireUrl(companies, "GET", "/companies/{id}/edit");
            requireUrl(companies, "POST", "/companies/{id}");
            requireOnlyDependsOn(companies, companyRepository, billRepository);
        }

        Class<?> bills = findClass("controller.BillController");
        if (bills != null) {
            requireController(bills);
            requireUrl(bills, "GET", "/companies/{companyId}/bills/new");
            requireUrl(bills, "POST", "/companies/{companyId}/bills");
            requireUrl(bills, "GET", "/bills/{id}/edit");
            requireUrl(bills, "POST", "/bills/{id}");
            requireUrl(bills, "GET", "/bills/{id}/delete");
            requireUrl(bills, "GET", "/bills/{id}/paid");
            requireOnlyDependsOn(bills, billRepository, companyRepository);
        }
    }

    // ================================================================ helpers

    private Class<?> loadQuietly(String name) {
        try {
            return Class.forName(BASE + name);
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    private Class<?> findClass(String name) {
        Class<?> found = loadQuietly(name);
        if (found == null) {
            problems.add("Missing class " + BASE + name + ". Check the package and the spelling.");
        }
        return found;
    }

    private void requireEntity(Class<?> type) {
        if (!hasAnnotationNamed(type, "jakarta.persistence.Entity")) {
            problems.add(type.getSimpleName() + " needs @Entity (from jakarta.persistence).");
        }
    }

    private void requireJpaRepository(Class<?> type) {
        boolean extendsJpa = false;
        for (Class<?> parent : type.getInterfaces()) {
            if (parent.getName().equals("org.springframework.data.jpa.repository.JpaRepository")) {
                extendsJpa = true;
            }
        }
        if (!type.isInterface() || !extendsJpa) {
            problems.add(type.getSimpleName() + " should be an interface that extends JpaRepository.");
        }
    }

    private void requireController(Class<?> type) {
        if (type.isAnnotationPresent(RestController.class)) {
            problems.add(type.getSimpleName() + " should use @Controller, not @RestController: it returns page names.");
        } else if (!type.isAnnotationPresent(Controller.class)) {
            problems.add(type.getSimpleName() + " needs @Controller.");
        }
    }

    private void requireField(Class<?> type, String name, Class<?> fieldType) {
        try {
            Field field = type.getDeclaredField(name);
            if (!field.getType().equals(fieldType)) {
                problems.add(type.getSimpleName() + "." + name + " should be a " + fieldType.getSimpleName()
                        + ", not a " + field.getType().getSimpleName() + ".");
            }
        } catch (NoSuchFieldException e) {
            String hint = closestName(name, fieldNames(type));
            problems.add("Missing field " + type.getSimpleName() + "." + name + " (" + fieldType.getSimpleName() + ")."
                    + (hint == null ? "" : " You have " + hint + ": is that a typo?"));
        }
    }

    private void requireGetterAndSetter(Class<?> type, String property, Class<?> propertyType) {
        requireMethod(type, false, propertyType, "get" + property);
        requireMethod(type, false, void.class, "set" + property, propertyType);
    }

    private void requireMethod(Class<?> type, boolean mustBeStatic, Class<?> returnType,
                               String name, Class<?>... parameterTypes) {
        String wanted = describe(type, name, parameterTypes);
        Method method;
        try {
            method = type.getMethod(name, parameterTypes);
        } catch (NoSuchMethodException e) {
            String hint = closestName(name, methodNames(type));
            problems.add("Missing method " + wanted + "."
                    + (hint == null ? "" : " You have " + hint + "(...): is that a typo, or are the parameters different?"));
            return;
        }
        if (!method.getReturnType().equals(returnType)) {
            problems.add(wanted + " should return " + returnType.getSimpleName()
                    + ", not " + method.getReturnType().getSimpleName() + ".");
        }
        if (mustBeStatic && !Modifier.isStatic(method.getModifiers())) {
            problems.add(wanted + " should be static.");
        }
    }

    /** Controllers may only need the repositories, so the MockMvc tests can replace them with mocks. */
    private void requireOnlyDependsOn(Class<?> controller, Class<?>... allowed) {
        Set<Class<?>> allowedTypes = new LinkedHashSet<>();
        for (Class<?> type : allowed) {
            if (type != null) allowedTypes.add(type);
        }
        Set<Class<?>> used = new LinkedHashSet<>();
        for (Constructor<?> constructor : controller.getDeclaredConstructors()) {
            used.addAll(List.of(constructor.getParameterTypes()));
        }
        for (Field field : controller.getDeclaredFields()) {
            if (field.isAnnotationPresent(Autowired.class)) {
                used.add(field.getType());
            }
        }
        for (Class<?> type : used) {
            if (!allowedTypes.contains(type)) {
                problems.add(controller.getSimpleName() + " needs a " + type.getSimpleName()
                        + ". It may only use " + names(allowedTypes) + ".");
            }
        }
    }

    private void requireUrl(Class<?> controller, String httpMethod, String url) {
        String wanted = normalise(url);
        String prefix = "";
        RequestMapping classMapping = controller.getAnnotation(RequestMapping.class);
        if (classMapping != null) {
            prefix = first(classMapping.value(), classMapping.path());
        }
        for (Method method : controller.getDeclaredMethods()) {
            for (String[] mapping : mappings(method, httpMethod)) {
                for (String path : mapping.length == 0 ? new String[] {""} : mapping) {
                    if (normalise(prefix + path).equals(wanted)) {
                        return;
                    }
                }
            }
        }
        problems.add(controller.getSimpleName() + " has no " + httpMethod + " " + url + " method.");
    }

    private List<String[]> mappings(Method method, String httpMethod) {
        List<String[]> result = new ArrayList<>();
        if (httpMethod.equals("GET")) {
            GetMapping get = method.getAnnotation(GetMapping.class);
            if (get != null) result.add(both(get.value(), get.path()));
        }
        if (httpMethod.equals("POST")) {
            PostMapping post = method.getAnnotation(PostMapping.class);
            if (post != null) result.add(both(post.value(), post.path()));
        }
        RequestMapping request = method.getAnnotation(RequestMapping.class);
        if (request != null) {
            for (RequestMethod m : request.method()) {
                if (m.name().equals(httpMethod)) result.add(both(request.value(), request.path()));
            }
        }
        return result;
    }

    /** "/companies/{companyId}/" and "/companies/{id}" mean the same URL, so names in {} are ignored. */
    private static String normalise(String path) {
        String result = path.replaceAll("\\{[^}]*}", "{}").replaceAll("/+", "/");
        if (!result.startsWith("/")) result = "/" + result;
        if (result.length() > 1 && result.endsWith("/")) result = result.substring(0, result.length() - 1);
        return result;
    }

    private static String[] both(String[] a, String[] b) {
        Set<String> all = new LinkedHashSet<>(List.of(a));
        all.addAll(List.of(b));
        return all.toArray(new String[0]);
    }

    private static String first(String[] a, String[] b) {
        if (a.length > 0) return a[0];
        if (b.length > 0) return b[0];
        return "";
    }

    private static boolean hasAnnotationNamed(Class<?> type, String annotationName) {
        for (Annotation annotation : type.getAnnotations()) {
            if (annotation.annotationType().getName().equals(annotationName)) return true;
        }
        return false;
    }

    private static List<String> fieldNames(Class<?> type) {
        List<String> names = new ArrayList<>();
        for (Field field : type.getDeclaredFields()) names.add(field.getName());
        return names;
    }

    private static List<String> methodNames(Class<?> type) {
        List<String> names = new ArrayList<>();
        for (Method method : type.getMethods()) names.add(method.getName());
        return names;
    }

    private static String names(Set<Class<?>> types) {
        List<String> names = new ArrayList<>();
        for (Class<?> type : types) names.add(type.getSimpleName());
        return names.isEmpty() ? "the repositories" : String.join(" and ", names);
    }

    private static String describe(Class<?> type, String name, Class<?>... parameterTypes) {
        List<String> names = new ArrayList<>();
        for (Class<?> p : parameterTypes) names.add(p.getSimpleName());
        return type.getSimpleName() + "." + name + "(" + String.join(", ", names) + ")";
    }

    /** The name the student most likely meant, or null if nothing is close. */
    private static String closestName(String wanted, List<String> candidates) {
        String best = null;
        int bestDistance = Integer.MAX_VALUE;
        for (String candidate : candidates) {
            if (candidate.equals(wanted)) continue;
            int distance = distance(wanted.toLowerCase(Locale.ROOT), candidate.toLowerCase(Locale.ROOT));
            if (distance < bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        int allowed = Math.max(2, wanted.length() / 4);
        return best != null && bestDistance <= allowed ? best : null;
    }

    private static int distance(String a, String b) {
        int[] previous = new int[b.length() + 1];
        int[] current = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) previous[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            current[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                current[j] = Math.min(Math.min(current[j - 1] + 1, previous[j] + 1), previous[j - 1] + cost);
            }
            int[] swap = previous;
            previous = current;
            current = swap;
        }
        return previous[b.length()];
    }
}
