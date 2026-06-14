package steps;

import base.BaseSteps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.HomeScreen;
import screens.VillasScreen;


public class GoIbiboSteps extends BaseSteps {

	
	HomeScreen home = new HomeScreen(driver);
	VillasScreen villa = new VillasScreen(driver);

	

	@Given("I navigate to Villas section")
	public void i_navigate_to_villas_section() {

		home.gotoVillas();

	}

	@When("I search for a property in area {string}")
	public void i_search_for_a_property_in_area_dubai(String area) {

		villa.searchProperty(area);

	}

	@Then("I select the checkin and checkout dates")
	public void i_select_the_checkin_and_checkout_dates() throws InterruptedException {
		
		villa.selectCheckinAndCheckoutDates();
		

	}

	@And("I click on view stays")
	public void i_click_on_view_stays() {
		
		villa.clickViewStays();
	

	}

	@And("I scroll till {string}")
	public void i_scroll_till_baity_hotel_apartments(String apartments) {

		villa.scrollToHotelApartment(apartments);
		
	}

}

