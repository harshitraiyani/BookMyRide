package com.example.bookmyride;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

// Chhote helper functions (sab screens mein kaam aate hain)
public class Utils {

    // Password ko seedha save nahi karte, pehle scrambled text (hash) banate hain
    public static String sha256(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(text.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Aaj ki date, jaise 09/12/2026
    public static String todayText() {
        return new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
    }

    // 9 digit ka PNR number
    public static String randomPnr() {
        return String.valueOf(100000000L + new Random().nextInt(900000000));
    }

    // Demo ke liye random seat (S1 se S72)
    public static String randomSeat() {
        return "S" + (1 + new Random().nextInt(72));
    }

    public static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    // Naya screen kholo aur purani screens band kar do (back button se wapas na jaa sake)
    public static void openScreen(Context context, Class<?> target) {
        Intent intent = new Intent(context, target);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);
    }
}