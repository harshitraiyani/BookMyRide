package com.example.bookmyride;

import com.example.bookmyride.data.BookingEntity;
import com.example.bookmyride.data.PassengerEntity;
import com.example.bookmyride.data.UserEntity;

// App ka current state (screens ke beech data pass karne ke liye).
// static fields ka matlab: ek hi app process mein sab screens ko ye values milti hain.
public class AppState {
    public static UserEntity currentUser;      // login kiya hua user
    public static String searchType = "TRAIN"; // TRAIN ya BUS
    public static String fromCity = "";
    public static String toCity = "";
    public static String travelDate = Utils.todayText();
    public static DummyData.Trip selectedTrip; // user ne jo trip choose ki
    public static PassengerEntity passenger;   // passenger form ka data
    public static BookingEntity lastBooking;   // abhi bani booking (confirm screen ke liye)

    public static void logout() {
        currentUser = null;
        selectedTrip = null;
        passenger = null;
        lastBooking = null;
    }
}