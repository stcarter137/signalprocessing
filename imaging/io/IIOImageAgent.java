package signalprocessing.imaging.io;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.FileImageInputStream;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.IOException;
import java.awt.image.RenderedImage;
import java.awt.image.Raster;
import java.awt.Transparency;
import java.awt.image.DataBuffer;
import java.awt.color.ICC_Profile;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import signalprocessing.imaging.builders.RectangularImage;


public class IIOImageAgent {

	public IIOImageAgent() {}

	public RenderedImage readToRenderedImage(String directory, String filename) throws IOException {

		FileInputStream fileIn = new FileInputStream(directory + java.io.File.separator + filename);
		ImageInputStream imageIn = ImageIO.createImageInputStream(fileIn);
		
		ImageReader reader = (ImageReader)ImageIO.getImageReaders(imageIn).next();
		
		reader.setInput(imageIn);
		RenderedImage img = reader.readAsRenderedImage(0, null);

		imageIn.close();

		return img;

	}

	public RenderedImage readToRenderedImage(String directory, String filename, String colorProfilePath) throws IOException {

		FileInputStream fileIn = new FileInputStream(directory + java.io.File.separator + filename);
		ImageInputStream imageIn = ImageIO.createImageInputStream(fileIn);
		
		ImageReader reader = (ImageReader)ImageIO.getImageReaders(imageIn).next();
		reader.setInput(imageIn);

		Raster raster = reader.readRaster(0, null);
		ICC_Profile profile = ICC_Profile.getInstance(colorProfilePath);
		ICC_ColorSpace space = new ICC_ColorSpace(profile);

        ColorModel colorModel = new ComponentColorModel(space, false, false, Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		imageIn.close();
		
		return RectangularImage.createInstance(colorModel, raster, raster.getWidth(), raster.getHeight());		

	}

	public void writeRenderedImageToFile(RenderedImage image, String directory, String filename, String fileFormat) throws IOException {//, IIOMetadata metadata) throws IOException {

		ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
		ImageOutputStream imageOut = javax.imageio.ImageIO.createImageOutputStream(byteOut);

		javax.imageio.ImageWriter writer = (javax.imageio.ImageWriter)ImageIO.getImageWritersByFormatName(fileFormat).next();

        javax.imageio.ImageWriteParam param = writer.getDefaultWriteParam();
  		param.setCompressionMode(javax.imageio.ImageWriteParam.MODE_EXPLICIT);

       	javax.imageio.metadata.IIOMetadata metadata = writer.getDefaultImageMetadata(new javax.imageio.ImageTypeSpecifier(image), param);

		writer.setOutput(imageOut);
		writer.write(metadata, new javax.imageio.IIOImage(image, null, null), null);

		imageOut.close();

		FileOutputStream fileOut = new FileOutputStream(new java.io.File(directory + java.io.File.separator + filename + "." + fileFormat));

		byteOut.writeTo(fileOut);

	}

	public int extractMagicNumber(String directory, String filename) throws IOException {

	   	FileInputStream inputStream = new FileInputStream(new File(directory + File.separator + filename));
	    byte[] bytes = new byte[8];

        inputStream.read(bytes, 0, 4);
        inputStream.close();

        return ((bytes[0]&0xff) << 24) | ((bytes[1]&0xff) << 16) | ((bytes[2]&0xff) << 8) | ((bytes[3]&0xff) << 0);

	}	

	public IIOMetadata extractMetadata(String directory, String filename) throws IOException {

		FileImageInputStream istream = new FileImageInputStream(new File(directory, filename));
		ImageReader reader = (ImageReader)ImageIO.getImageReaders(istream).next();

		reader.setInput(istream);

		IIOMetadata meta = reader.getImageMetadata(0);
		reader.dispose();

		return meta;

	}

	public IIOMetadata createMetadata(RenderedImage image, String format) {

		ImageWriter writer = (ImageWriter)ImageIO.getImageWritersByFormatName(format).next();

		ImageTypeSpecifier type = new javax.imageio.ImageTypeSpecifier(image);
		ImageWriteParam param = writer.getDefaultWriteParam();

		IIOMetadata meta = writer.getDefaultImageMetadata(type, param);

		writer.dispose();

		return meta;

	}

}