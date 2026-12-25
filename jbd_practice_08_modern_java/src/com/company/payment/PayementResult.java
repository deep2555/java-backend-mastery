package com.company.payment;

/*
 * need java 21 for that 
 * Approach A: Type pattern
 * Type Pattern: Checks the object type and gives us a reference to the entire object.
 
 * public String generateResponse(PayementResult result) {

    return switch (result) {

        case PaymentSuccess success ->
            "Transaction ID: " + success.transactionId();

        case PaymentFailure failure ->
            "Reason: " + failure.reason();

        case PaymentPending pending ->
            "Waiting Minutes: " + pending.waitingMinutes();
    };
}

Approach B: Record pattern
Record Pattern: Checks the object type and directly extracts its individual components.
public String generateResponse(PayementResult result) {

    return switch (result) {

        case PaymentSuccess(var transactionId, var amount) ->
            "Transaction ID: " + transactionId
            + ", Amount: " + amount;

        case PaymentFailure(var errorCode, var reason) ->
            "Error Code: " + errorCode
            + ", Reason: " + reason;

        case PaymentPending(var transactionId, var waitingMinutes) ->
            "Transaction ID: " + transactionId
            + ", Waiting Minutes: " + waitingMinutes;
    };
}

*/

public sealed interface PayementResult permits PaymentSuccess, PaymentFailure, PaymentPending {

}

record PaymentSuccess(String transactionId, double amount) implements PayementResult {

}

record PaymentFailure(int errorCode, String reason) implements PayementResult {

}

record PaymentPending(String transactionId, int waitingMinutes) implements PayementResult {

}

class PaymentResultService {

	public String generateResponse(PayementResult result) {

		if (result instanceof PaymentSuccess success) {
			return "transaction id is " + success.transactionId() + " amount " + success.amount();
		}

		else if (result instanceof PaymentFailure failure) {
			return "error code is " + failure.errorCode() + " with reason  " + failure.reason();
		}

		else if (result instanceof PaymentPending pending) {
			return "transaction id is " + pending.transactionId() + " with waiting time of  "
					+ pending.waitingMinutes();
		}
		throw new IllegalArgumentException("Invalid payment result");
	}
}