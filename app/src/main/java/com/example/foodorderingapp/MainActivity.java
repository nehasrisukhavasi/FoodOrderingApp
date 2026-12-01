package com.example.foodorderingapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView cartCount, totalAmount;
    TextView cartDetails;

    Button addPizza, addBurger;
    Button viewCart, removePizza, removeBurger, checkout;

    int pizzaCount = 0;
    int burgerCount = 0;
    int totalItems = 0;
    int totalPrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);
                    return insets;
                });

        cartCount = findViewById(R.id.cartCount);
        totalAmount = findViewById(R.id.totalAmount);
        cartDetails = findViewById(R.id.cartDetails);

        addPizza = findViewById(R.id.addPizza);
        addBurger = findViewById(R.id.addBurger);

        viewCart = findViewById(R.id.viewCart);
        removePizza = findViewById(R.id.removePizza);
        removeBurger = findViewById(R.id.removeBurger);
        checkout = findViewById(R.id.checkout);

        addPizza.setOnClickListener(v -> {
            pizzaCount++;
            updateCart();
            Toast.makeText(this, "Pizza added!",
                    Toast.LENGTH_SHORT).show();
        });

        addBurger.setOnClickListener(v -> {
            burgerCount++;
            updateCart();
            Toast.makeText(this, "Burger added!",
                    Toast.LENGTH_SHORT).show();
        });

        viewCart.setOnClickListener(v -> showCart());

        removePizza.setOnClickListener(v -> {
            if (pizzaCount > 0) {
                pizzaCount--;
                updateCart();
            } else {
                Toast.makeText(this, "No pizza to remove",
                        Toast.LENGTH_SHORT).show();
            }
        });

        removeBurger.setOnClickListener(v -> {
            if (burgerCount > 0) {
                burgerCount--;
                updateCart();
            } else {
                Toast.makeText(this, "No burger to remove",
                        Toast.LENGTH_SHORT).show();
            }
        });

        checkout.setOnClickListener(v -> placeOrder());

        updateCart();
    }

    private void updateCart() {
        totalItems = pizzaCount + burgerCount;
        totalPrice = (pizzaCount * 199) + (burgerCount * 149);

        cartCount.setText("Cart (" + totalItems + ") 🛒");
        totalAmount.setText("Total: ₹" + totalPrice);

        if (totalItems == 0) {
            cartDetails.setText("Your cart is empty");
        } else {
            String details =
                    "🍕 Margherita Pizza: " + pizzaCount +
                            "\n🍔 Cheese Burger: " + burgerCount +
                            "\nTotal Items: " + totalItems +
                            "\nTotal Amount: ₹" + totalPrice;

            cartDetails.setText(details);
        }
    }

    private void showCart() {
        if (totalItems == 0) {
            Toast.makeText(this, "Your cart is empty",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String details =
                "Your Cart\n\n" +
                        "🍕 Margherita Pizza: " + pizzaCount +
                        " x ₹199 = ₹" + (pizzaCount * 199) + "\n\n" +
                        "🍔 Cheese Burger: " + burgerCount +
                        " x ₹149 = ₹" + (burgerCount * 149) + "\n\n" +
                        "Total Items: " + totalItems +
                        "\nTotal Amount: ₹" + totalPrice;

        new AlertDialog.Builder(this)
                .setTitle("Shopping Cart 🛒")
                .setMessage(details)
                .setPositiveButton("OK", null)
                .show();
    }

    private void placeOrder() {
        if (totalItems == 0) {
            Toast.makeText(this, "Please add food first",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String orderDetails =
                "Order placed successfully! 🎉\n\n" +
                        "Pizza: " + pizzaCount + "\n" +
                        "Burger: " + burgerCount + "\n\n" +
                        "Total Amount: ₹" + totalPrice;

        new AlertDialog.Builder(this)
                .setTitle("Order Confirmation")
                .setMessage(orderDetails)
                .setPositiveButton("Done", (dialog, which) -> {
                    pizzaCount = 0;
                    burgerCount = 0;
                    updateCart();
                    Toast.makeText(this, "Thank you for ordering!",
                            Toast.LENGTH_LONG).show();
                })
                .show();
    }
}