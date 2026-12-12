
// Spring Boot backend address
const API_BASE_URL = "http://localhost:8080";

// Get HTML elements
const cityInput = document.getElementById("cityInput");
const searchButton = document.getElementById("searchButton");
const searchResults = document.getElementById("searchResults");

// Store the destinations returned by the API
let destinations = [];


// Search destination function
async function searchDestinations() {

    const city = cityInput.value.trim();

    // Check whether the input is empty
    if (city === "") {
        searchResults.textContent = "Please enter a city name.";
        return;
    }

    searchResults.textContent = "Searching for destinations... ✨";

    try {

        // Send GET request to Spring Boot
        const response = await fetch(
            `${API_BASE_URL}/api/destinations/search?city=${encodeURIComponent(city)}`
        );

        // Check whether request was successful
        if (!response.ok) {
            throw new Error("Unable to search destinations.");
        }

        // Convert JSON response into JavaScript object
        const data = await response.json();

        destinations = data.results || [];

        // Check whether any destinations were found
        if (destinations.length === 0) {
            searchResults.textContent = "No destinations found. Try another city.";
            return;
        }

        // Display search results
        displayDestinations();

    } catch (error) {

        console.error("Search error:", error);

        searchResults.textContent =
            "Something went wrong. Please check whether your backend is running.";

    }
}


// Display destinations on the website


function displayDestinations() {

    searchResults.innerHTML = "";

    destinations.forEach((destination) => {

        const card = document.createElement("div");
        card.className = "destination-card";

        const cityName = document.createElement("h3");
        cityName.textContent = destination.name;

        const countryName = document.createElement("p");
        countryName.textContent = destination.country || "Country unavailable";

        const coordinates = document.createElement("p");
        coordinates.textContent =
            `Latitude: ${destination.latitude} | Longitude: ${destination.longitude}`;

        // WEATHER BUTTON
        const weatherButton = document.createElement("button");
        weatherButton.textContent = "Check Weather ☁️";
        weatherButton.className = "weather-button";

        const weatherResult = document.createElement("div");
        weatherResult.className = "weather-result";

        weatherButton.addEventListener("click", async function () {

            weatherResult.textContent = "Checking weather...";

            try {

                const url =
                    `${API_BASE_URL}/api/weather?latitude=${destination.latitude}&longitude=${destination.longitude}`;

                const response = await fetch(url);

                if (!response.ok) {
                    throw new Error("Weather information unavailable.");
                }

                const data = await response.json();
                const current = data.current;

                weatherResult.textContent =
                    `Temperature: ${current.temperature_2m}°C | ` +
                    `Feels like: ${current.apparent_temperature}°C | ` +
                    `Humidity: ${current.relative_humidity_2m}%`;

            } catch (error) {

                console.error(error);
                weatherResult.textContent =
                    "Unable to load weather. Please try again.";

            }

        });


        // ADD TO WISHLIST BUTTON
        const saveButton = document.createElement("button");
        saveButton.textContent = "♡ Add to Wishlist";
        saveButton.className = "save-button";

        saveButton.addEventListener("click", async function () {

            saveButton.disabled = true;
            saveButton.textContent = "Saving...";

            try {

                const url =
                    `${API_BASE_URL}/api/wishlist/search?city=${encodeURIComponent(destination.name)}`;

                const response = await fetch(url, {
                    method: "POST"
                });

                if (!response.ok) {
                    throw new Error("Could not save destination.");
                }

                const savedDestination = await response.json();

                alert(`${savedDestination.city} added to your wishlist! ♡`);

                saveButton.textContent = "✓ Added to Wishlist";

                // Refresh the wishlist
                loadWishlist();

            } catch (error) {

                console.error("Wishlist error:", error);

                alert("Unable to save destination. Please try again.");

                saveButton.disabled = false;
                saveButton.textContent = "♡ Add to Wishlist";

            }

        });


        // ADD ELEMENTS TO CARD
        card.appendChild(cityName);
        card.appendChild(countryName);
        card.appendChild(coordinates);
        card.appendChild(weatherButton);
        card.appendChild(weatherResult);
        card.appendChild(saveButton);

        searchResults.appendChild(card);

    });

}


// LOAD SAVED DESTINATIONS
async function loadWishlist() {

    const wishlistContainer =
        document.getElementById("wishlistContainer");

    wishlistContainer.textContent = "Loading your wishlist...";

    try {

        const response = await fetch(
            `${API_BASE_URL}/api/wishlist`
        );

        if (!response.ok) {
            throw new Error("Unable to load wishlist.");
        }

        const wishlist = await response.json();

        wishlistContainer.innerHTML = "";

        if (wishlist.length === 0) {

            wishlistContainer.textContent =
                "Your wishlist is waiting for its first adventure! ♡";

            return;
        }

        wishlist.forEach((destination) => {

            const card = document.createElement("div");
            card.className = "destination-card";

            const city = document.createElement("h3");
            city.textContent = destination.city;

            const country = document.createElement("p");
            country.textContent = destination.country;

            const notes = document.createElement("p");
            notes.textContent =
                destination.notes || "A new place to dream about! ✨";

            card.appendChild(city);
            card.appendChild(country);
            card.appendChild(notes);

            wishlistContainer.appendChild(card);

        });

    } catch (error) {

        console.error("Wishlist loading error:", error);

        wishlistContainer.textContent =
            "Unable to load your wishlist.";

    }

}


// LOAD WISHLIST WHEN WEBSITE OPENS
loadWishlist();




// Run search when button is clicked
searchButton.addEventListener("click", searchDestinations);


// Also allow search using Enter key
cityInput.addEventListener("keydown", function(event) {

    if (event.key === "Enter") {
        searchDestinations();
    }

});
