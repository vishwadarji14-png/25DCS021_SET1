package club.app;

import club.model.*;

public class Main {
    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        // Creating memberships

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("karan", 12);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Created: " + members[i].receipt());
        }

        // Testing invalid duration

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Freeze requests

        int[] freezeRequests = {20, 15, 30, 10};

        for (int i = 0; i < members.length; i++) {

            Membership m = members[i];

            if (m instanceof Freezable) {

                Freezable f = (Freezable) m;

                try {
                    f.freeze(freezeRequests[i]);

                    System.out.println(
                        m.getName() + ": frozen "
                        + f.getFrozenDays() + " day(s)"
                    );
                }
                catch (FreezeLimitException e) {
                    System.out.println(
                        m.getName() + ": " + e.getMessage()
                    );
                }

            } else {

                System.out.println(
                    m.getName() + ": freezing not available for "
                    + m.type()
                );
            }
        }

        // Final summary

        double total = 0;

        for (int i = 0; i < members.length; i++) {
            total = total + members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());

        System.out.println(
            "Total fees: Rs. " + String.format("%.2f", total)
        );
    }
}