
package com.ridehailing.check;

import com.ridehailing.model.common.Money;

public class MoneyTest {

    public static void main(String[] args) {

        Money m1 = Money.of("10.005");
        Money m2 = Money.of(20);
        Money m3 = Money.of("10.00");

        System.out.println("Money 1: " + m1);
        System.out.println("Money 2: " + m2);

        System.out.println(
                "Addition: " + m1.plus(m3));

        System.out.println(
                "Subtraction: " +
                m2.minus(m3));

        System.out.println(
                "Equality: " +
                Money.of(20).equals(Money.of("20.00")));

        try {

            Money result =
                    Money.of(10).minus(Money.of(20));

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Expected Exception: " + e.getMessage());
        }
    }
}
