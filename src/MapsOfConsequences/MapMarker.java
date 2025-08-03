package MapsOfConsequences;

import de.fhpotsdam.unfolding.geo.Location;
import de.fhpotsdam.unfolding.marker.SimplePointMarker;
import processing.core.PGraphics;

public interface MapMarker{
	
	public abstract void drawMarker(PGraphics pg, Location location);
	public abstract void showTitle(PGraphics pg, Location location);
	public abstract void colorMarker(PGraphics pg, SimplePointMarker spm);
	
}
