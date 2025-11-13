package figure1;

public class Fig1Main {
    public static void main(String[] args) {
        Amazon amazon = new Amazon();
        Dropbox dropbox = new Dropbox();

        amazon.createServer("us-east-1");
        amazon.listServers("us-east-1");
        System.out.println("Amazon CDN: " + amazon.getCDNAddress());

        amazon.storeFile("report.pdf");
        System.out.println("Read: " + amazon.getFile("report.pdf"));

        dropbox.storeFile("photo.jpg");
        System.out.println("Read: " + dropbox.getFile("photo.jpg"));
    }
}

