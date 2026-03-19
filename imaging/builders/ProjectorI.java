package signalprocessing.imaging.builders;

import java.awt.image.Raster;
import java.awt.image.WritableRaster; 

public interface ProjectorI {

	public void project(double x, double y, Raster sourceRaster, Raster destinationRaster, FilteringPreferences preferences);

}
