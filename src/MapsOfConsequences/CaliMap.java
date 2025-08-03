package MapsOfConsequences;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import de.fhpotsdam.unfolding.UnfoldingMap;
import de.fhpotsdam.unfolding.data.Feature;
import de.fhpotsdam.unfolding.data.GeoJSONReader;
import de.fhpotsdam.unfolding.geo.Location;
import de.fhpotsdam.unfolding.marker.AbstractShapeMarker;
import de.fhpotsdam.unfolding.marker.Marker;
import de.fhpotsdam.unfolding.marker.SimplePointMarker;
import de.fhpotsdam.unfolding.marker.SimplePolygonMarker;
//import de.fhpotsdam.unfolding.providers.Google;
import de.fhpotsdam.unfolding.providers.MBTilesMapProvider;
import de.fhpotsdam.unfolding.providers.Microsoft;
import de.fhpotsdam.unfolding.utils.MapUtils;
import processing.core.PApplet;
import processing.core.PGraphics;

public class CaliMap extends PApplet {
	/**
	 * 
	 */	
	private static final long serialVersionUID = 1L;
	private static final boolean offline = false;
	public static String mbTilesString = "blankLight-1-3.mbtiles";
	private UnfoldingMap cali;
	private List<Marker> greenZonesMarkers;
	private List<Marker> cityMarkers;
	private String greenZonesFile = "C:/Users/RolandoJose/workspace/HumanitarianLogistics/Data/greenZones.geo.json";
	private String citiesFile = "C:/Users/RolandoJose/workspace/HumanitarianLogistics/Data/citiesFile.geo.json";
	public int squareCounter;
	
	PGraphics pg;
	private double step;
	
	public void setup() {
		size(1000, 1000, OPENGL);
		if (offline) {
			cali = new UnfoldingMap(this, 10, 10, 490, 980, new MBTilesMapProvider(mbTilesString));
		}
		else {
			cali = new UnfoldingMap(this, 10, 10, 490, 980, new Microsoft.RoadProvider());
			//cali = new UnfoldingMap(this, 10, 10, 980, 980, new Google.GoogleMapProvider());
		}
		cali.zoomAndPanTo(12, new Location(3.359, -76.52));
		MapUtils.createDefaultEventDispatcher(this, cali);
		/*
		 * Handles the creation of the un populated zones markers and takes care of shading them
		 * at the moment of setting up the map.  For that, it first creates a List of features out
		 * of the geo.json file that contains the un populated zones.  After that, it then creates
		 * simple markers out of that list of features and calls them greenZonesMarkers and then
		 * it adds the markers to the map object called cali
		 */
		List<Feature> unpopulatedZones = GeoJSONReader.loadData(this, greenZonesFile);
		greenZonesMarkers = MapUtils.createSimpleMarkers(unpopulatedZones);
		List<Feature> cities = GeoJSONReader.loadData(this, citiesFile);
		double lat = 3.534546;
		double lon =  -76.620756;
		step =  0.0005;
		cityMarkers = MapUtils.createSimpleMarkers(cities);
		cali.addMarkers(cityMarkers);
		cali.addMarkers(greenZonesMarkers);
		addSquareMarkersToCityMap(lat, lon);
		shadeCities();
		shadeUnpopulatedZones();
		System.out.println(squareCounter);
	}
	
	public void draw() {
		cali.draw();
		double lat = 3.534546;
		double lon =  -76.620756;
		SimplePointMarker sp = new SimplePointMarker();
		sp.setLocation(new Location(lat, lon));
		sp.draw(cali);
	}
	
	private void shadeUnpopulatedZones() {
		for (Marker marker : greenZonesMarkers)
		{
			marker.setColor(color(0, 128, 43, 80));
		}
	}
	
	private void shadeCities() {
		for(Marker marker : cityMarkers)
		{
			marker.setColor(color(204, 255, 255, 50));
		}
	}
	
	private Location getCentroidOfSquare(double lat, double lon) {
		return new Location(lat + step / 2, lon + step / 2);
	}
	
	private SimplePolygonMarker createSquareMarkerAtLocation(double lat, double lon) {
		List<Location> polygons = new ArrayList<Location>();
		polygons.add(new Location(lat, lon));
		polygons.add(new Location(lat, lon + step));
		polygons.add(new Location(lat + step, lon + step));
		polygons.add(new Location(lat + step, lon));
		SimplePolygonMarker spm = new SimplePolygonMarker();
		spm.addLocations(polygons);
		int color = new Color(255, 0, 0, 40).getRGB();
		spm.setColor(color);
		spm.setStrokeColor(color);
		return spm;
	}
	
	private void addSquareMarkersToCityMap(double lat, double lon) {
		double tempLat = lat;
		double tempLon = lon;
		for(int i = 0; i < 550; i++)
		{
			tempLat -= i * step;
			for(int j = 0; j < 3000; j++)
			{
				tempLon += j * step;
				Location centroid = getCentroidOfSquare(tempLat, tempLon);
				if(((AbstractShapeMarker) cityMarkers.get(0)).isInsideByLocation(centroid) &&
						!isCentroidSquareAtUnpopulatedZone(centroid))
				{
					cali.addMarker(createSquareMarkerAtLocation(tempLat, tempLon));
					tempLon += step;
					squareCounter += 1;
				}
				tempLon = lon;
			}
			tempLat = lat;
		}
	}
	
	private boolean isCentroidSquareAtUnpopulatedZone(Location centroid) {
		for(int i = 0; i < greenZonesMarkers.size(); i++)
		{
			if(((AbstractShapeMarker) greenZonesMarkers.get(i)).isInsideByLocation(centroid))
				return true;
		}
		return false;
	}
}
