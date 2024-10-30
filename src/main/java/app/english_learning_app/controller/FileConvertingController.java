package app.english_learning_app.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@RestController
public class FileConvertingController {

    @Value("${file.server}")
    private String fileServerDirectory;
    @GetMapping("/get-all-list")
    public List<Path>  getAllListOfMp3Files() throws IOException {
        Path directory = Paths.get(fileServerDirectory);
        List<Path> list = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
            for (Path path:stream
                 ) {
                list.add(path);
            }

        }
        return list;
    }


    @GetMapping("/get-base-64")
    public String getBase64FormOfMp3(@RequestParam  String fileName) throws IOException {
        File file = new File(fileServerDirectory +fileName);
        FileInputStream fis = new FileInputStream(file);
        byte[] bytes = new byte[(int) file.length()];
        fis.read(bytes);
        fis.close();
        return Base64.getEncoder().encodeToString(bytes);
    }
}
