package com.example.eCommerceBackend.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final String KEY_ID = "rzp_live_S5iIwITfAd6MY8";
    private static final String KEY_SECRET = "2gp0Xy2Gt81RIybm3S2hOFsM";

    private final RazorpayClient razorpayClient;

    public PaymentService() {
        try {
            this.razorpayClient = new RazorpayClient(KEY_ID, KEY_SECRET);
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to initialize Razorpay client", e);
        }
    }

    public String createRazorpayOrder(int amountInRupees) throws RazorpayException {
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amountInRupees * 100); // in paise
        orderRequest.put("currency", "INR");

        Order order = razorpayClient.orders.create(orderRequest);
        return order.toString();
    }
    public boolean verifyRazorpaySignature(String razorpayOrderId,
                                           String razorpayPaymentId,
                                           String razorpaySignature) throws RazorpayException {
        String payload = razorpayOrderId + "|" + razorpayPaymentId;
        return Utils.verifySignature(payload, razorpaySignature, KEY_SECRET);
    }

    public String getRazorpayKeyId() {
        return KEY_ID;
    }
}
