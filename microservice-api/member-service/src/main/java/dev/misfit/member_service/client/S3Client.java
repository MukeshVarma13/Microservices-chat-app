package dev.misfit.member_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "S3-SERVICE")
public interface S3Client {
    @PostMapping(value = "/s3/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    String uploadFile(@RequestPart("file") MultipartFile file);

    @GetMapping("/s3/download/{fileName}")
    byte[] downloadFile(@PathVariable String fileName);

    @DeleteMapping("/s3/delete/{fileName}")
    Boolean deleteFile(@PathVariable String fileName);
}
