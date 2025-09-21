package hearingaidreminder.controller;

import hearingaidreminder.pojo.domain.User;
import hearingaidreminder.pojo.service.UserService;
import hearingaidreminder.util.AuthUtils;
import hearingaidreminder.util.Results;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/avatar")
@Tag(name = "头像上传接口")
public class AvatarController {
    @Resource
    private UserService userService;
    
    @Value("${file.upload-dir}")
    private String uploadDir;

    // 上传头像
    @PostMapping
    @Operation(summary = "上传头像")
    public Results upload(@RequestParam("file") MultipartFile file) throws IOException {
        String userId = AuthUtils.getCurrentUserId();
        User user = userService.getById(userId);

        String fileName = UUID.randomUUID().toString() + ".jpg";
        // 安全校验
        String filename = StringUtils.cleanPath(fileName);
        Path uploadPath = Paths.get(uploadDir);
        
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        Path filePath = uploadPath.resolve(filename);
        file.transferTo(filePath.toFile());

        user.setAvatarUrl(fileName);
        userService.updateById(user);
        
        return Results.ok("上传成功");
    }


}
