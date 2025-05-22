/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.helper;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Pk
 */

public class BASE64DecodedMultipartFile implements MultipartFile {
        private final byte[] imgContent;
        private final String nombreImagen;
        private final String extension;
        private final String contentType;

        public BASE64DecodedMultipartFile(byte[] imgContent, String nombreImagen, String extension, String contentType) {
            this.imgContent = imgContent;
            this.nombreImagen = nombreImagen;
            this.extension = extension;
            this.contentType = contentType;
        }

        @Override
        public String getName() {            
            return nombreImagen;
        }

        @Override
        public String getOriginalFilename() {
            // TODO - implementation depends on your requirements
            return nombreImagen;
        }

        @Override
        public String getContentType() {
            // TODO - implementation depends on your requirements
            return contentType;
        }

        @Override
        public boolean isEmpty() {
            return imgContent == null || imgContent.length == 0;
        }

        @Override
        public long getSize() {
            return imgContent.length;
        }

        @Override
        public byte[] getBytes() throws IOException {
            return imgContent;
        }

        @Override
        public InputStream getInputStream() throws IOException {
            return new ByteArrayInputStream(imgContent);
        }

        @Override
        public void transferTo(File dest) throws IOException, IllegalStateException { 
            new FileOutputStream(dest).write(imgContent);
        }
        
        public String getExtension() {
            return extension;
        }
    }