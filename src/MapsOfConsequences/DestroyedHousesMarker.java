package MapsOfConsequences;

import de.fhpotsdam.unfolding.geo.Location;
import de.fhpotsdam.unfolding.marker.SimplePointMarker;
import processing.core.PGraphics;

public class DestroyedHousesMarker extends SimplePointMarker implements MapMarker {

	public DestroyedHousesMarker(Location location) {
		super(location);
		// TODO Auto-generated constructor stub
	}
	
	public double workOutExpectedHousesDestroyed(Location epicenter,
			Location centroid, double depth, double magnitude){
		return 0;
	}

	@Override
	public void drawMarker(PGraphics pg, Location location) {
		// TODO Auto-generated method stub
		pg.ellipse(50, 50, 50, 50);	
	}

	@Override
	public void showTitle(PGraphics pg, Location location) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void colorMarker(PGraphics pg, SimplePointMarker spm) {
		// TODO Auto-generated method stub
		
	}

}
