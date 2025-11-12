/* src/main/resources/static/js/utils.js */

/**
 * Utility function to dynamically adjust elements based on the time of day.
 * This can add a nice touch of polish to the application.
 */
function setDynamicTheme() {
    const now = new Date();
    const hour = now.getHours();
    const navbar = document.querySelector('.navbar');

    // Check if it's nighttime (e.g., between 7 PM and 6 AM)
    if (hour >= 19 || hour < 6) {
        // Nighttime: Navbar is already dark, but we ensure the style is applied.
        if (navbar) {
            // Ensure classes are set correctly for dark theme
            navbar.classList.remove('navbar-light', 'bg-light');
            navbar.classList.add('navbar-dark', 'bg-dark');
        }
        console.log("Night Mode Activated (7 PM - 6 AM).");
    } else {
        // Daytime: Use a lighter theme for the navbar
        if (navbar) {
            navbar.classList.remove('navbar-dark', 'bg-dark');
            navbar.classList.add('navbar-light', 'bg-light');
        }
        console.log("Day Mode Activated (6 AM - 7 PM).");
    }
}

// Run the function when the page loads
document.addEventListener('DOMContentLoaded', setDynamicTheme);