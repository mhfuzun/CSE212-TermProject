package com.PortakalMini.Asset.Sound;

import com.PortakalMini.Asset.AssetLoader;

import javax.sound.sampled.*;
import java.io.IOException;

public class Sound {
    private Clip clip;

    // Sınıf oluşturulurken ses dosyası belleğe yüklenir
    public Sound(String filePath) {
        try {
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(
                AssetLoader.openResource(filePath)
            );
            
            clip = AudioSystem.getClip();
            clip.open(audioIn);
            
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Desteklenmeyen ses formatı: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Dosya bulunamadı veya okunamadı: " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.out.println("Ses hattı kullanılamıyor: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ses hatası: " + e.getMessage());
        }
    }

    // Sesi baştan başlatarak oynatır (Zıplama, ateş etme vb. efektler için)
    public void play() {
        if (clip != null) {
            clip.setFramePosition(0); // Sesi en başa sar
            clip.start();             // Oynat
        }
    }

    // Arka plan müziği için sesi sürekli döngüye sokar
    public void loop() {
        if (clip != null) {
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    // Sesi durdurur
    public void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }
}
