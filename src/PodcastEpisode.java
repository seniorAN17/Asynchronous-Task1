public class PodcastEpisode extends ContentItem {
    private String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        this.hostName = hostName;
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        int ageFactor = (age <= 2) ? 3 : 1;
        return 0.03 * getDurationMinutes() + ageFactor;
    }

    @Override
    public String toString() {
        return "PodcastEpisode{" +
                super.toString() +
                ", hostName='" + hostName + '\'' +
                '}';
    }
}
