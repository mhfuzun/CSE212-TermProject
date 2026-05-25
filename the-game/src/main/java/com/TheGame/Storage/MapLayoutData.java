package com.TheGame.Storage;

public class MapLayoutData {
    public String name;
    public String[] mapLayout;
    public int mapWidth;
    public int mapHeight;

    public MapLayoutData() {
        
    }

    public MapLayoutData(String name, String[] mapLayout, int mapWidth, int mapHeight) {
        this.name = name;
        this.mapLayout = copyLayout(mapLayout);
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
    }

    public MapLayoutData copy() {
        return new MapLayoutData(name, mapLayout, mapWidth, mapHeight);
    }

    private static String[] copyLayout(String[] source) {
        if (source == null) {
            return null;
        }

        String[] copy = new String[source.length];
        System.arraycopy(source, 0, copy, 0, source.length);
        return copy;
    }
}
