package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] requestedDays = {20, 15, 30, 10};
        for (int i = 0; i < names.length; i++) {
            for (Membership membership : memberships) {
                if (!membership.getName().equals(names[i])) {
                    continue;
                }

                if (membership instanceof Freezable) {
                    Freezable freezable = (Freezable) membership;
                    try {
                        freezable.freeze(requestedDays[i]);
                        System.out.println(membership.getName() + ": frozen "
                                + requestedDays[i] + " day(s)");
                    } catch (FreezeLimitException exception) {
                        System.out.println(membership.getName() + ": "
                                + exception.getMessage());
                    }
                } else {
                    System.out.println(membership.getName()
                            + ": freezing not available for " + membership.type());
                }
                break;
            }
        }

        double total = 0;
        for (Membership membership : memberships) {
            total += membership.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format(Locale.ROOT, "%.2f", total));
    }
}
