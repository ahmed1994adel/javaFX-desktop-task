package com.helper;

import java.io.FileOutputStream;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.NotFoundException;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

public class QRCode {

    //static function that creates QR Code
    public static void generateQRcode(String data, String path, String charset, Map map, int h, int w) throws WriterException, IOException
    {
        //the BitMatrix class represents the 2D matrix of bits
        //MultiFormatWriter is a factory class that finds the appropriate Writer subclass for the BarcodeFormat requested and encodes the barcode with the supplied contents.
        BitMatrix matrix = new MultiFormatWriter().encode(new String(data.getBytes(charset), charset), BarcodeFormat.QR_CODE, w, h);
        MatrixToImageWriter.writeToFile(matrix, path.substring(path.lastIndexOf('.') + 1), new File(path));
    }

    public void generate(){

        //data that we want to store in the QR code
        String str= "THE HABIT OF PERSISTENCE IS THE HABIT OF VICTORY.";
        //path where we want to get QR Code
        String path = "C:\\Users\\aadel\\Documents\\QR.png";
        //Encoding charset to be used
        String charset = "UTF-8";
        Map<EncodeHintType, ErrorCorrectionLevel> hashMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();
        //generates QR code with Low level(L) error correction capability
        hashMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
        //invoking the user-defined method that creates the QR code
        try {
            generateQRcode(str, path, charset, hashMap, 200, 200);//increase or decrease height and width accodingly
        } catch (WriterException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        //prints if the QR code is generated
        System.out.println("QR Code created successfully.");

    }

    //user-defined method that reads the QR code
    public static String readQRcode(String path, String charset, Map map) throws FileNotFoundException, IOException, NotFoundException
    {
        BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(new BufferedImageLuminanceSource(ImageIO.read(new FileInputStream(path)))));
        Result rslt = new MultiFormatReader().decode(binaryBitmap);
        return rslt.getText();
    }

    public void read(){
        //path where the QR code is saved
        String path = "C:\\Users\\aadel\\Documents\\QR.pngfox";
        //Encoding charset to be used
        String charset = "UTF-8";
        Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();
        //generates QR code with Low level(L) error correction capability
        hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
        try {
            System.out.println("Data stored in the QR Code is: \n"+ readQRcode(path, charset, hintMap));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (NotFoundException e) {
            e.printStackTrace();
        }
    }

    public void testPDF(){

        //Step - 1 :Create Document object that will hold the code
        Document qr_code_Example = new Document(new Rectangle(360, 852));
         // Step-2: Create PdfWriter object for the document
        try {
            PdfWriter writer = PdfWriter.getInstance(qr_code_Example, new FileOutputStream("C:\\Users\\aadel\\Documents\\Motivation.pdf"));
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        // Step -3: Open document for editing
        qr_code_Example.open();
        //Step-4: Create New paragraph for QR Summary
        try {
            qr_code_Example.add(new Paragraph("Wow, we created a QR Code in PDF document using iText Java"));
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        //Step-5: Create QR Code by using BarcodeQRCode Class
         BarcodeQRCode my_code = new BarcodeQRCode("Example QR Code Creation in Itext", 1, 1, null);
        //Step-6: Get Image corresponding to the input string
        Image qr_image = null;
        try {
            qr_image = my_code.getImage();
        } catch (BadElementException e) {
            e.printStackTrace();
        }
        //Step-7: Stamp the QR image into the PDF document
        try {
            qr_code_Example.add(qr_image);
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        //Step-8: Close the PDF document
         qr_code_Example.close();

    }

    public void QR_PDF() throws DocumentException {
        Document document = new Document();
        PdfWriter writer = null;
        try {
            writer = PdfWriter.getInstance(document, new FileOutputStream("C:\\Users\\aadel\\Documents\\barcode.pdf"));
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        document.open();

        /*PdfContentByte cb = writer.getDirectContent();
        Barcode128 barcode128 = new Barcode128();
        barcode128.setCode("memorynotfound.com");
        barcode128.setCodeType(Barcode.CODE128);
        Image code128Image = barcode128.createImageWithBarcode(cb, null, null);

        document.add(code128Image);

        document.newPage();

        Barcode39 barcode39 = new Barcode39();
        barcode39.setCode("123456789");
        Image code39Image = barcode39.createImageWithBarcode(cb, null, null);

        document.add(code39Image);

        document.newPage();

        BarcodeEAN barcodeEAN = new BarcodeEAN();
        barcodeEAN.setCode("3210123456789");
        barcodeEAN.setCodeType(Barcode.EAN13);
        Image codeEANImage = barcodeEAN.createImageWithBarcode(cb, null, null);

        document.add(codeEANImage);
        */


        Paragraph name = new Paragraph(String.valueOf("Name: Ahmed Adel Ahmed"));

        Paragraph phone = new Paragraph(String.valueOf("Phone: 01129380866"));

        Paragraph email = new Paragraph(String.valueOf("Email: foxahmed66@gmail.com"));

        Paragraph line = new Paragraph("_________________________________________________________________________\n");

        Paragraph test = new Paragraph(String.valueOf("We are beside you try .... to scan QR-Code"));





        BarcodeQRCode barcodeQRCode = new BarcodeQRCode("https://shofha.com", 1000, 1000, null);
        Image codeQrImage = null;

        codeQrImage = barcodeQRCode.getImage();

        codeQrImage.scaleAbsolute(200, 200);

        document.add(name);
        document.add(email);
        document.add(phone);
        document.add(line);
        document.add(test);

        document.add(codeQrImage);


        document.close();
    }

}
