
public enum Zone {
    NORTH_CENTRAL(new String[]{"Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau"}),
    NORTH_EAST(new String[]{"Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"}),
    NORTH_WEST(new String[]{"Jigawa", "Kaduna", "Kano", "Katsina", "Kebbi", "Sokoto", "Zamfara"}),
    SOUTH_EAST(new String[]{"Abia", "Anambra", "Ebonyi", "Enugu", "Imo"}),
    SOUTH_SOUTH(new String[]{"Akwa Ibom", "Bayelsa", "Cross River", "Delta", "Edo", "Rivers"}),
    SOUTH_WEST(new String[]{"Ekiti", "Lagos", "Ogun", "Ondo", "Osun", "Oyo"});

    private final String[] states;

    private Zone(String[] states) {
        this.states = states;
    }

    public boolean containsState(String state) {
        for(int i = 0; i < this.states.length; ++i) {
            if (this.states[i].equalsIgnoreCase(state.trim())) {
                return true;
            }
        }

        return false;
    }
}
