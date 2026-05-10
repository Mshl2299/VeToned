package ui.console;

public interface MealPlannerState {

    // planning
    /**
     * Migrate to more of a classic console program (think DICT)
     * Create your own RFC Specification
     * 
     * MealPlanner
     * 
     * Ideas
     * 
     * create, view edit + sort, shopping list, 
     * 
     * 
     * 
     */

    /**
     * Command:
     * today
     * or t
     * 
     * View today's day plan. 
     * If there is no plan, prints "No meal plans today."
     * 
     * 
    */

    /**
     * Command:
     * create recipe .. .. .. ... 
     * or c r
     * 
     * Create a recipe and add it to the list of recipes
     * Changes the state from HOME to CREATING
     * If already in CREATING, does nothing
    */

    /**
     * Command:
     * create dayplan .. .. .. ... 
     * or c dp
     * 
     * Create a dayPlan and add it to the list of dayPlans
     * Changes the state from HOME to CREATING
     * If already in CREATING, does nothing
    */

    /**
     * Command:
     * list recipe .. ...
     * or list r
     * 
     * Lists all current recipes by index and name
     */
}
