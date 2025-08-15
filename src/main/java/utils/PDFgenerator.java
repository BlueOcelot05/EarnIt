package utils;
//import com.ironsoftware.ironpdf.PdfDocument;
import com.ironsoftware.ironpdf.render.ChromePdfRenderOptions;
import com.itextpdf.forms.PdfAcroForm;
import com.itextpdf.forms.fields.PdfFormCreator;
import com.itextpdf.forms.fields.PdfFormField;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
//import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.AcroFields;
import dao.selfemploymentform.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
//import com.itextpdf.text.pdf.PdfReader;
//import com.itextpdf.text.pdf.PdfStamper;
//import com.itextpdf.text.pdf.AcroFields;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import model.selfemploymentform.entrepreneurform.EntrepreneurFormResponse;
import com.itextpdf.kernel.pdf.PdfReader;

public class PDFgenerator {

    public static BufferedImage decodeImage(String dataUrl) throws IOException {
        String base64Image = dataUrl.split(",")[1];
        byte[] imageBytes = Base64.getDecoder().decode(base64Image);
        ByteArrayInputStream bis = new ByteArrayInputStream(imageBytes);
        BufferedImage image = ImageIO.read(bis);
        bis.close();
        return image;
    }

    public static void addImageToPdf(PdfDocument pdfDoc, BufferedImage bufferedImage) throws IOException {
        Document document = new Document(pdfDoc);
        int numberOfPages = pdfDoc.getNumberOfPages();
        PdfPage lastPage = pdfDoc.getPage(numberOfPages);
        Rectangle pageSize = lastPage.getPageSize();
        ImageData imageData = ImageDataFactory.create(bufferedImage, null);
        Image image = new Image(imageData);
        float width = 200;
        float height = 100;
        image.scaleToFit(width, height);
        float x = (pageSize.getWidth() - image.getImageScaledWidth() - 40) / 2;
        float y = 70;
        image.setFixedPosition(numberOfPages-1, x, y);
        document.add(image);
    }

    public void fillPDFEmployment(PdfDocument pdfDoc, Map<String, String> values) {
        PdfAcroForm form = PdfFormCreator.getAcroForm(pdfDoc, true);
        for (String key : values.keySet()) {
            PdfFormField field = form.getField(key);
            if (field != null) {
                field.setValue(values.get(key));
            }
        }
    }

    public void fillPDFWithCombinedData(PdfDocument pdfDoc, String email) {
        Map<String, String> employmentData = EmploymentFormDao.INSTANCE.getEmplymentForm(email);
        Map<String, String> entrepreneurData = EntrepreneurFormDao.INSTANCE.getEntrepreneurForm(email);
        Map<String, String> vatData = VatFormDao.INSTANCE.getVatForm(email);
        Map<String, String> signatureData = SignaturesDao.INSTANCE.getSignatureForm(email);
        Map<String, String> natureData = NatureOfCompanyDao.INSTANCE.getNatureOfCompanyForm(email);
        Map<String, String> combinedData = combineMaps(employmentData, entrepreneurData,natureData, vatData, signatureData);

        fillPDFEmployment(pdfDoc, combinedData);
    }

    public Map<String, String> combineMaps(Map<String, String>... maps) {
        Map<String, String> combinedMap = new HashMap<>();
        for (Map<String, String> map : maps) {
            combinedMap.putAll(map);
        }
        return combinedMap;
    }
    public void generatePDF(String email) {
        System.out.println("Starting PDF generation for email: " + email);

        String dataUrl = SignaturesDao.INSTANCE.getSignatureImage(email);
        if (dataUrl == null) {
            System.err.println("ERROR: Signature data URL is null for email: " + email);
            return;
        }

        BufferedImage decodedImage;
        try {
            decodedImage = decodeImage(dataUrl);
        } catch (IOException e) {
            System.err.println("ERROR: Could not decode image for email: " + email);
            e.printStackTrace();
            return;
        }

        InputStream pdfTemplateStream = getClass().getClassLoader().getResourceAsStream("Application Form_2.pdf");
        if (pdfTemplateStream == null) {
            System.err.println("ERROR: PDF template not found for email: " + email);
            return;
        }

        String pdfFileName = "form_" + email.replaceAll("[^a-zA-Z0-9]", "_") + ".pdf";
        String outputDir = "C:\\Users\\adoma\\Documents\\earnit5_\\resources";
        String outputPdfPath = outputDir + File.separator + pdfFileName;

        try (PdfDocument pdfDoc = new PdfDocument(new PdfReader(pdfTemplateStream), new PdfWriter(outputPdfPath))) {
            fillPDFWithCombinedData(pdfDoc, email);
            addImageToPdf(pdfDoc, decodedImage);
        } catch (IOException e) {
            System.err.println("ERROR: Could not fill PDF for email: " + email);
            e.printStackTrace();
            return;
        }

        System.out.println("PDF filled and image added successfully for email: " + email);
    }

    //        public static void main(String[] args) {
    //        PDFgenerator d = new PDFgenerator();
    //
    //        String email = "kolonos@gmail.com";
    //        String dataUrl = SignaturesDao.INSTANCE.getSignatureImage(email);
    //        BufferedImage decodedImage = null;
    //        try {
    //            decodedImage = decodeImage(dataUrl);
    //        } catch (IOException e) {
    //            throw new RuntimeException(e);
    //        }
    //        String pdfPath = "src/main/resources/Application Form_2.pdf";
    //        String outputPdfPath = "./resources/skata_with_image_and_filled.pdf";
    //
    //        try (PdfDocument pdfDoc = new PdfDocument(new PdfReader(pdfPath), new PdfWriter(outputPdfPath))) {
    //            d.fillPDFWithCombinedData(pdfDoc, email);
    //            addImageToPdf(pdfDoc, decodedImage);
    //        } catch (IOException e) {
    //            throw new RuntimeException(e);
    //        }
    //
    //        System.out.println("PDF filled and image added successfully.");
    //    }
}