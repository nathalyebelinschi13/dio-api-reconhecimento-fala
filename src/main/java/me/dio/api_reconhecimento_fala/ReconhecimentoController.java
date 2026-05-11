package me.dio.api_reconhecimento_fala;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/audio")
public class ReconhecimentoController {

    @PostMapping("/transcrever")
    public ResponseEntity<String> transcrever(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok("Sucesso! O arquivo " + file.getOriginalFilename() + " chegou à API.");
    }
}