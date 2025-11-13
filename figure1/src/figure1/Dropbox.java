package figure1;

public class Dropbox implements CloudStorageProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("Dropbox storing file: " + name);
    }

    @Override
    public String getFile(String name) {
        return "Dropbox file content for " + name;
    }
}

