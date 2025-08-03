package MapsOfConsequences;

import de.fhpotsdam.unfolding.geo.Location;
import de.fhpotsdam.unfolding.marker.SimplePointMarker;
import processing.core.PGraphics;



public abstract class CommonCityMarker extends SimplePointMarker{
	
	public CommonCityMarker(Location location) {
		super(location);
	}

	public CommonCityMarker(Location location, java.util.HashMap<java.lang.String,java.lang.Object> properties) {
		super(location, properties);
	}
	
	public abstract void drawMarker(PGraphics pg, float x, float y);
	
	public abstract void showTitle(PGraphics pg, float x, float y);
	
}
