public class ZoneFinder {
    public ZoneFinder() {
    }

    public Zone findZone(String state) {
        for(int i = 0; i < Zone.values().length; ++i) {
            Zone zone = Zone.values()[i];
            if (zone.containsState(state)) {
                return zone;
            }
        }

        return null;
    }
}
