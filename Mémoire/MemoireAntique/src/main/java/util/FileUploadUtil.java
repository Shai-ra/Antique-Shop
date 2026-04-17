package util;

import java.io.File;
import jakarta.servlet.http.Part;

public final class FileUploadUtil {
    private static final long MAX_SIZE = 5L * 1024L * 1024L;
    private static final String[] ALLOWED = {".jpg", ".jpeg", ".png", ".webp"};

    private FileUploadUtil() {
    }

    public static String saveImage(Part part, String uploadDir) throws Exception {
        String fileName = getFileName(part);
        if (fileName == null || fileName.trim().isEmpty() || part.getSize() == 0) {
            return null;
        }
        if (part.getSize() > MAX_SIZE) {
            throw new Exception("Image must be under 5MB.");
        }
        String extension = fileName.substring(fileName.lastIndexOf('.')).toLowerCase();
        boolean allowed = false;
        for (String value : ALLOWED) {
            if (value.equals(extension)) {
                allowed = true;
                break;
            }
        }
        if (!allowed) {
            throw new Exception("Only JPG, PNG, and WEBP images are allowed.");
        }

        File dir = new File(uploadDir);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new Exception("Unable to create upload directory.");
        }

        String stored = System.currentTimeMillis() + "_" + Math.round(Math.random() * 9000 + 1000) + extension;
        part.write(new File(dir, stored).getAbsolutePath());
        return "/uploads/items/" + stored;
    }

    private static String getFileName(Part part) {
        String header = part.getHeader("content-disposition");
        if (header == null) {
            return null;
        }
        String[] pieces = header.split(";");
        for (String piece : pieces) {
            String trimmed = piece.trim();
            if (trimmed.startsWith("filename")) {
                return trimmed.substring(trimmed.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return null;
    }
}

