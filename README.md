# My Personal Project

## Proposal

The application will serve as a smart recipe and shopping list manager. Users start by selecting ingredients they already have at home and optionally choose a cuisine type (American, Chinese, Japanese, Italian, etc.). The application will then generate a ranked list of recipes that match the available ingredients. Recipes with the highest overlap (fewest missing ingredients) are listed first. For each recipe, the program will display the missing ingredients if there is one. Once users check off the recipes they want to cook, any missing ingredients in the recipes will be automatically added to a shopping list.

This application is helpful for people who want to quickly figure out what dishes they can make with existing ingredients. Since the app automatically builds a shopping list of missing items, students and busy individuals can easily planning groceries without wasting time.

This project is interesting because it solves the problem of deciding what to cook based on limited ingredients. For me, I often need to keep track of what ingredients I have and what recipes I want to try. Having a tool to automatically generate a shopping list would save time and reduce mistakes when grocery shopping.


## User Stories

- As a user, I want to be able to add a recipe to my recipe collection and specify its name, cuisine type and list of ingredients.
- As a user, I want to be able to view a list of recipes in my collection so that I can see what options are available.
- As a user, I want to be able to select the ingredients I currently have at home and a cuisine type, so that the application can generate a list of recipes showing the overlap with my available ingredients and the missing items.
- As a user, I want to be able to select one or more recipes from the recommended list so that the missing ingredients are automatically added to a shopping list.
- As a user, when I select the quit option from the application menu, I want to be reminded to save my recipe list and shopping list to file and have the option to do so or not.
- As a user, when I start the application, I want to be given the option to load my recipe list and shopping list from file.

# Instructions for End User

- You can view the panel that displays the recipes that have already been added to your recipe list by clicking the button "View Recipes" on the left sidebar. Then, you can see all recipes currently stored in your collection on the left side of the main display area.

- You can generate the first required action related to the user story "adding multiple recipes to a recipe list by clicking the button labelled "Add Recipe" on the left sidebar. This will open small dialog boxes where you can enter the recipes title, cuisine type, and multiple ingredients.

- You can generate the second required action related to the user story "finding recipes by ingredients" by clicking the button labelled "Find Recipes". This allows you to input available ingredients and cuisine type. The application will display all matching recipes in the middle panel and can also add all missing ingredients to your shopping list.

- You can generate the second required action related to the user story "finding recipes by ingredients" by clicking the button labelled "Find Recipes". This allows you to input available ingredients and cuisine type. The application will display all matching recipes in the middle panel and can also add all missing ingredients to your shopping list.

- You can locate my visual component by observing the splash screen image that appears briefly when the application starts.

- You can save the state of my application by clicking the button labelled "Save Data" on the left sidebar. This saves all recipes and your shopping list into the file `./data/userData.json`.

- You can reload the state of my application by clicking the button labelled "Load Data" on the left sidebar. This restores your previously saved recipes and shopping list from the same file.

# Phase 4: Task 2

===== EVENT LOG =====
Wed Nov 26 22:48:33 PST 2025
Added recipe: omelette
--------------------
Wed Nov 26 22:49:25 PST 2025
Added recipe: cookie
--------------------
Wed Nov 26 22:49:47 PST 2025
Ingredient added to shopping list: flour
--------------------
Wed Nov 26 22:49:47 PST 2025
Ingredient added to shopping list: chocolate
--------------------

# Phase 4: Task 3

If I had more time to improve my design, first I would increase the cohesion of the GUI. Right now, `RecipeAppGUI` handles many differnet responsibilities, including displaying information, processing user input, and performing model updates. This makes the class large and difficult to maintain. Therefore I would refactor the function for adding recipes, finding matches, and update the shopping list into a seperate class. So that the GUI would focus only on showing information. Also, I would reduce coupling between the GUI and model, and add exceptions for checking invalid data that users input. These would prevents invalid states and make the program more robust.