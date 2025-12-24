void main() {
    System.out.println("--- Content Items Test ---");

    int currentYear = 2025;

    // Create a VideoLecture
    VideoLecture lecture = new VideoLecture("Advanced Java", 2024, 45, "4K");
    System.out.println(lecture);
    System.out.println("License Cost: " + lecture.getLicenseCost(currentYear));

    System.out.println();

    // Create a PodcastEpisode
    PodcastEpisode podcast = new PodcastEpisode("Tech Talk", 2020, 60, "John Doe");
    System.out.println(podcast);
    System.out.println("License Cost: " + podcast.getLicenseCost(currentYear));
}