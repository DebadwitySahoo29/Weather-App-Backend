package com.example.jpa.dto;

public class Root{
    public Location location;
    public Current current;

    public Root() {
    }
    
    public Root(Location location, Current current) {
        this.location = location;
        this.current = current;
    }
    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }
    public Current getCurrent() {
        return current;
    }
    public void setCurrent(Current current) {
        this.current = current;
    }

        
}
