package com.example.movesmart.ui

import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.RootMatchers.isPlatformPopup
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.movesmart.R
import org.hamcrest.CoreMatchers.instanceOf
import org.hamcrest.CoreMatchers.`is`
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


// Task 5 — end-to-end UI tests via Espresso, complementing the isolated
// ViewModel unit tests above. These run the real Activity, real
// RouteRepository, real RouteDataSource — verifying the full flow
// actually works together, not just each piece in isolation.
//
// Note: the repository's artificial delay (simulating async fetch
// latency) isn't tracked by Espresso's default idling mechanism, since
// it isn't a real network/AsyncTask call. A short Thread.sleep is used
// here as a pragmatic simplification for this project's scope; a
// production test suite would register a proper IdlingResource instead.
@RunWith(AndroidJUnit4::class)
class MainActivityEspressoTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private fun selectDropdownOption(dropdownId: Int, optionText: String) {
        onView(withId(dropdownId)).perform(click())
        onData(org.hamcrest.CoreMatchers.allOf(instanceOf(String::class.java), `is`(optionText)))
            .inRoot(isPlatformPopup())
            .perform(click())
    }

    @Test
    fun searchingValidPair_displaysRouteResults() {
        selectDropdownOption(R.id.fromDropdown, "Berlin Hauptbahnhof")
        selectDropdownOption(R.id.toDropdown, "Alexanderplatz")
        onView(withId(R.id.searchButton)).perform(click())

        Thread.sleep(1600) // wait out the repository's artificial delay

        onView(withId(R.id.routesRecyclerView)).check(matches(isDisplayed()))
    }

    @Test
    fun searchingUnconnectedPair_displaysErrorMessage() {
        selectDropdownOption(R.id.fromDropdown, "Berlin Hauptbahnhof")
        selectDropdownOption(R.id.toDropdown, "Zoologischer Garten")
        onView(withId(R.id.searchButton)).perform(click())

        Thread.sleep(1600)

        onView(withId(R.id.errorText)).check(matches(isDisplayed()))
    }
}