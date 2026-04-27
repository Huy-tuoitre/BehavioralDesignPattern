public class Client {
    public static void main(String[] args) {
        String fileUrl = "https://www.google.com/images/branding/googlelogo/1x/googlelogo_color_272x92dp.png";
        String destination = "google_logo.png";

        // Sử dụng thông qua Proxy
        Downloader downloader = new FileDownloaderProxy();

        // Client không cần truyền User-Agent nữa, cực kỳ tiện lợi!
        downloader.download(fileUrl, destination);
    }
}
