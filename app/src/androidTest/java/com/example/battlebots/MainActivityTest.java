package com.example.battlebots;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.Matchers.containsString;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testEmptyFieldsValidation() {
        // Click add without entering anything
        Espresso.onView(ViewMatchers.withId(R.id.buttonAdd))
                .perform(ViewActions.click());

        // Check if error message is shown in the output text
        Espresso.onView(ViewMatchers.withId(R.id.textOutput))
                .check(ViewAssertions.matches(ViewMatchers.withText(containsString("Please fill in all fields"))));
    }

    @Test
    public void testSuccessfulDeployment() {
        // Enter data
        Espresso.onView(ViewMatchers.withId(R.id.editName))
                .perform(ViewActions.typeText("UnitTester"), ViewActions.closeSoftKeyboard());
        Espresso.onView(ViewMatchers.withId(R.id.editType))
                .perform(ViewActions.typeText("QA-Bot"), ViewActions.closeSoftKeyboard());
        Espresso.onView(ViewMatchers.withId(R.id.editPower))
                .perform(ViewActions.typeText("100"), ViewActions.closeSoftKeyboard());
        Espresso.onView(ViewMatchers.withId(R.id.editHealth))
                .perform(ViewActions.typeText("100"), ViewActions.closeSoftKeyboard());

        // Click Add
        Espresso.onView(ViewMatchers.withId(R.id.buttonAdd))
                .perform(ViewActions.click());

        // Check for success message
        Espresso.onView(ViewMatchers.withId(R.id.textOutput))
                .check(ViewAssertions.matches(ViewMatchers.withText(containsString("Bot added!"))));
    }

    @Test
    public void testHangarDisplay() {
        // Just click "View Hangar" and check if it changes output
        Espresso.onView(ViewMatchers.withId(R.id.buttonShow))
                .perform(ViewActions.click());

        // Even if empty, it shouldn't crash and should probably show nothing or existing bots
        Espresso.onView(ViewMatchers.withId(R.id.textOutput))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}