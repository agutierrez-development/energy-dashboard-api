package com.energy.dashboard.data;

import com.energy.dashboard.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class DataProvider {

    private final List<User> users;
    private final Map<Integer, List<EnergyDataPoint>> energyData;
    private double alertThreshold = 500.0;
    private String adminDisplayName = "Admin User";

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public DataProvider() {
        this.users = initUsers();
        this.energyData = initEnergyData();
    }

    // ── Authentication ──────────────────────────────────────────────

    public boolean authenticate(String username, String password) {
        return ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password);
    }

    // ── Users ───────────────────────────────────────────────────────

    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public List<User> searchUsers(String query) {
        String lower = query.toLowerCase(Locale.ROOT);
        return users.stream()
                .filter(u -> u.getName().toLowerCase(Locale.ROOT).contains(lower))
                .collect(Collectors.toList());
    }

    // ── Energy ──────────────────────────────────────────────────────

    public EnergyResponse getEnergyData(int userId, String period) {
        List<EnergyDataPoint> allPoints = energyData.getOrDefault(userId, Collections.emptyList());

        LocalDate now = LocalDate.now();
        LocalDate cutoff;
        switch (period) {
            case "week":
                cutoff = now.minusDays(7);
                break;
            case "month":
                cutoff = now.minusMonths(1);
                break;
            case "year":
                cutoff = now.minusYears(1);
                break;
            default:
                cutoff = now.minusMonths(1);
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<EnergyDataPoint> filtered = allPoints.stream()
                .filter(dp -> {
                    LocalDate d = LocalDate.parse(dp.getDate(), fmt);
                    return !d.isBefore(cutoff) && !d.isAfter(now);
                })
                .collect(Collectors.toList());

        double totalGen = filtered.stream().mapToDouble(EnergyDataPoint::getGeneration).sum();
        double totalCon = filtered.stream().mapToDouble(EnergyDataPoint::getConsumption).sum();
        double exportToGrid = Math.max(0, totalGen - totalCon);
        double minGen = filtered.stream().mapToDouble(EnergyDataPoint::getGeneration).min().orElse(0);
        double maxGen = filtered.stream().mapToDouble(EnergyDataPoint::getGeneration).max().orElse(0);
        double minCon = filtered.stream().mapToDouble(EnergyDataPoint::getConsumption).min().orElse(0);
        double maxCon = filtered.stream().mapToDouble(EnergyDataPoint::getConsumption).max().orElse(0);

        // Monthly overview — always current month
        YearMonth currentMonth = YearMonth.now();
        List<EnergyDataPoint> monthPoints = allPoints.stream()
                .filter(dp -> {
                    LocalDate d = LocalDate.parse(dp.getDate(), fmt);
                    return YearMonth.from(d).equals(currentMonth);
                })
                .collect(Collectors.toList());

        double monthGen = monthPoints.stream().mapToDouble(EnergyDataPoint::getGeneration).sum();
        double monthCon = monthPoints.stream().mapToDouble(EnergyDataPoint::getConsumption).sum();
        MonthlyOverview overview = new MonthlyOverview(
                currentMonth.toString(), monthGen, monthCon, Math.max(0, monthGen - monthCon));

        EnergyResponse response = new EnergyResponse();
        response.setDataPoints(filtered);
        response.setTotalGeneration(round(totalGen));
        response.setTotalConsumption(round(totalCon));
        response.setExportToGrid(round(exportToGrid));
        response.setMinDailyGeneration(round(minGen));
        response.setMaxDailyGeneration(round(maxGen));
        response.setMinDailyConsumption(round(minCon));
        response.setMaxDailyConsumption(round(maxCon));
        response.setMonthlyOverview(overview);
        return response;
    }

    // ── Settings ────────────────────────────────────────────────────

    public double getAlertThreshold() {
        return alertThreshold;
    }

    public void setAlertThreshold(double threshold) {
        this.alertThreshold = threshold;
    }

    public String getAdminDisplayName() {
        return adminDisplayName;
    }

    public void setAdminDisplayName(String displayName) {
        this.adminDisplayName = displayName;
    }

    // ── Init helpers ────────────────────────────────────────────────

    private List<User> initUsers() {
        return List.of(
            new User(1, "Alice Johnson", "alice.johnson@energy.com"),
            new User(2, "Bob Smith", "bob.smith@energy.com"),
            new User(3, "Carol Williams", "carol.williams@energy.com"),
            new User(4, "David Brown", "david.brown@energy.com"),
            new User(5, "Eva Martinez", "eva.martinez@energy.com"),
            new User(6, "Frank Davis", "frank.davis@energy.com"),
            new User(7, "Grace Wilson", "grace.wilson@energy.com"),
            new User(8, "Henry Taylor", "henry.taylor@energy.com"),
            new User(9, "Irene Anderson", "irene.anderson@energy.com"),
            new User(10, "Jack Thomas", "jack.thomas@energy.com"),
            new User(11, "Karen Jackson", "karen.jackson@energy.com"),
            new User(12, "Leo White", "leo.white@energy.com"),
            new User(13, "Mia Harris", "mia.harris@energy.com"),
            new User(14, "Nathan Clark", "nathan.clark@energy.com"),
            new User(15, "Olivia Lewis", "olivia.lewis@energy.com"),
            new User(16, "Paul Robinson", "paul.robinson@energy.com"),
            new User(17, "Quinn Walker", "quinn.walker@energy.com"),
            new User(18, "Rachel Hall", "rachel.hall@energy.com"),
            new User(19, "Sam Allen", "sam.allen@energy.com"),
            new User(20, "Tina Young", "tina.young@energy.com")
        );
    }

    private Map<Integer, List<EnergyDataPoint>> initEnergyData() {
        Map<Integer, List<EnergyDataPoint>> data = new HashMap<>();
        Random rng = new Random(42); // fixed seed for reproducible data
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (User user : users) {
            List<EnergyDataPoint> points = new ArrayList<>();
            LocalDate start = LocalDate.now().minusYears(1);
            LocalDate end = LocalDate.now();

            for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
                double gen = 10 + rng.nextDouble() * 40;  // 10–50 kWh
                double con = 8 + rng.nextDouble() * 35;   // 8–43 kWh
                points.add(new EnergyDataPoint(d.format(fmt), round(gen), round(con)));
            }
            data.put(user.getId(), points);
        }
        return data;
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
