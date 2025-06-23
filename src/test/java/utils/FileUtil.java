package utils;

import globalmanagers.Constants;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.URL;
import java.nio.file.Paths;

@Slf4j
public class FileUtil {

    public static void downloadImage(URL url, String filename) throws IOException {
        log.info("begin to download {}", url.toString());
        log.info("file root directory: {}", Paths.get(".").toAbsolutePath().normalize().toFile());
        InputStream in = new BufferedInputStream(url.openStream());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[1024];
        int n = 0;
        while (-1!=(n=in.read(buf)))
        {
            out.write(buf, 0, n);
        }
        out.close();
        in.close();
        byte[] response = out.toByteArray();
        FileOutputStream fos = new FileOutputStream(Paths.get(".").toAbsolutePath().normalize().toFile()+"/"+filename);
        fos.write(response);
        fos.close();
        log.info("file downloaded successfully");

    }
}
