package pt4.plays;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public class StatementPrinter {

    public String print(Invoice invoice, Map<String, Play> plays) {
        int totalAmount = 0;
        int volumeCredits = 0;
        String result = String.format("Statement for %s\n", invoice.customer);

        for (var perf : invoice.performances) {
            var play = plays.get(perf.playID);
            var thisAmount = calculateAmount(perf, play);
            volumeCredits += calculateVolumeCredits(perf, play);

            result += formatPerformanceLine(perf, play, thisAmount);
            totalAmount += thisAmount;
        }

        result += String.format("Amount owed is %s\n", NumberFormat.getCurrencyInstance(Locale.US).format(totalAmount / 100));
        result += String.format("You earned %s credits\n", volumeCredits);
        return result;
    }

    private int calculateAmount(Performance perf, Play play) {
        int thisAmount = 0;
        switch (play.type) {
            case "tragedy":
                thisAmount = 40000;
                if (perf.audience > 30) {
                    thisAmount += 1000 * (perf.audience - 30);
                }
                break;
            case "comedy":
                thisAmount = 30000;
                if (perf.audience > 20) {
                    thisAmount += 10000 + 500 * (perf.audience - 20);
                }
                thisAmount += 300 * perf.audience;
                break;
            default:
                throw new Error("unknown type: " + play.type);
        }
        return thisAmount;
    }

    private int calculateVolumeCredits(Performance perf, Play play) {
        int credits = Math.max(perf.audience - 30, 0);
        if ("comedy".equals(play.type)) credits += Math.floor(perf.audience / 5);
        return credits;
    }

    private String formatPerformanceLine(Performance perf, Play play, int thisAmount) {
        NumberFormat frmt = NumberFormat.getCurrencyInstance(Locale.US);
        return String.format("  %s: %s (%s seats)\n", play.name, frmt.format(thisAmount / 100), perf.audience);
    }
}