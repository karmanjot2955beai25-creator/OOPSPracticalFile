public class SystemInfo {
    public static void main(String[] args) {

        String javaVersion = System.getProperty("java.version");
        String os = System.getProperty("os.name");
        String user = System.getProperty("user.name");
        String architecture = System.getProperty("os.arch");
        String directory = System.getProperty("user.dir");

        System.out.println("SYSTEM INFORMATION");
        System.out.println("Java Version: " + javaVersion);
        System.out.println("Operating System: " + os);
        System.out.println("User Name: " + user);
        System.out.println("Architecture: " + architecture);
        System.out.println("Working Directory: " + directory);
    }
}
