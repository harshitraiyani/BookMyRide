package com.example.bookmyride;

import java.util.ArrayList;
import java.util.List;

// Dummy data: real API aane tak yahi use hoga.
public class DummyData {

    // Ek train ya bus trip
    public static class Trip {
        public final String type;     // TRAIN ya BUS
        public final String name;
        public final String fromCity;
        public final String toCity;
        public final String departure;
        public final String arrival;
        public final int fare;

        public Trip(String type, String name, String fromCity, String toCity,
                    String departure, String arrival, int fare) {
            this.type = type;
            this.name = name;
            this.fromCity = fromCity;
            this.toCity = toCity;
            this.departure = departure;
            this.arrival = arrival;
            this.fare = fare;
        }

        public int getTax() {
            return fare * 5 / 100;   // 5% tax (demo)
        }

        public int getTotal() {
            return fare + getTax();
        }
    }

    // Live train status ka data
    public static class LiveStatus {
        public final String trainNo;
        public final String trainName;
        public final String currentStation;
        public final String nextStation;
        public final int delayMinutes;
        public final String eta;

        public LiveStatus(String trainNo, String trainName, String currentStation,
                          String nextStation, int delayMinutes, String eta) {
            this.trainNo = trainNo;
            this.trainName = trainName;
            this.currentStation = currentStation;
            this.nextStation = nextStation;
            this.delayMinutes = delayMinutes;
            this.eta = eta;
        }
    }

    private static final List<Trip> TRIPS = new ArrayList<>();
    private static final List<LiveStatus> LIVE = new ArrayList<>();

    static {
        TRIPS.add(new Trip("TRAIN", "Pink City Express (101)", "Delhi", "Jaipur", "06:00", "12:30", 650));
        TRIPS.add(new Trip("TRAIN", "Jaipur Superfast (202)", "Delhi", "Jaipur", "15:00", "21:00", 480));
        TRIPS.add(new Trip("BUS", "Volvo AC Seater", "Delhi", "Jaipur", "22:00", "04:00", 900));
        TRIPS.add(new Trip("TRAIN", "Gujarat Mail (303)", "Mumbai", "Ahmedabad", "20:00", "06:00", 520));
        TRIPS.add(new Trip("BUS", "Gujarat Roadways Express", "Ahmedabad", "Rajkot", "07:00", "11:30", 350));
        TRIPS.add(new Trip("BUS", "Volvo Sleeper", "Mumbai", "Pune", "09:00", "13:00", 400));

        LIVE.add(new LiveStatus("101", "Pink City Express", "Kishangarh", "Ajmer", 12, "09:42 AM"));
        LIVE.add(new LiveStatus("202", "Jaipur Superfast", "Gandhinagar", "Mehsana", 0, "03:15 PM"));
        LIVE.add(new LiveStatus("303", "Gujarat Mail", "Vadodara", "Anand", 25, "11:05 PM"));
    }

    // Search: type + from + to match karne wali trips
    public static List<Trip> searchTrips(String type, String from, String to) {
        List<Trip> result = new ArrayList<>();
        for (Trip t : TRIPS) {
            if (t.type.equals(type)
                    && t.fromCity.equalsIgnoreCase(from.trim())
                    && t.toCity.equalsIgnoreCase(to.trim())) {
                result.add(t);
            }
        }
        return result;
    }

    // Train number se live status dhoondho (nahi mila to null)
    public static LiveStatus findLiveStatus(String trainNo) {
        for (LiveStatus s : LIVE) {
            if (s.trainNo.equals(trainNo)) {
                return s;
            }
        }
        return null;
    }
}