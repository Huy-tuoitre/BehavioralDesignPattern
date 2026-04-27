import java.io.*;
import java.net.URL;
import java.net.URLConnection;

public class FileDownloader implements Downloader{
    private String userAgent;

    public FileDownloader(String userAgent) {
        this.userAgent = userAgent;
    }

    @Override
    public void download(String urlString, String destinationPath) {
        try {
            URL url = new URL(urlString);
            URLConnection connection = url.openConnection();

            // Thiết lập User-Agent để "giả danh" trình duyệt
            connection.setRequestProperty("User-Agent", this.userAgent);

            // Mở luồng đọc từ mạng và luồng ghi vào máy
            try (InputStream is = connection.getInputStream();
                 FileOutputStream fos = new FileOutputStream(destinationPath)) {

                byte[] buffer = new byte[4096];
                int bytesRead;

                System.out.println("Đang tải file...");
                while ((bytesRead = is.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesRead);
                }
                System.out.println("Tải file hoàn tất: " + destinationPath);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi tải file: " + e.getMessage());
        }
    }
}
