package com.facebook.utility;

import java.util.concurrent.ThreadLocalRandom;

import com.github.javafaker.Faker;

public class FakerUtil {

    static final Faker faker = new Faker();

    public static String getFirstName() {

        int randomNum = ThreadLocalRandom.current().nextInt(1000, 9999);
        return faker.name().firstName() + randomNum; //sayali6465

    }

    public static String getLastName() {

        int randomNum = ThreadLocalRandom.current().nextInt(1000, 9999);
        return faker.name().lastName() + randomNum;

    }

}
