package me.darkphantom1337.anrealmod.Subjects;

import me.darkphantom1337.anrealmod.Files.FileManager;

public class Generator {
	
	private FileManager fm;
	
	String name;
	int buffer;
	String xyz;
	String key;
		
	public Generator(String name, int buffer, String xyz, String key) {
		name = this.name;
		buffer = this.buffer;
		xyz = this.xyz;
		key = this.key;
		fm.datafile().set("Generators." + "G-" + key, name + ";" + buffer + ";" + xyz);
	}
	
	public void setName(String name) {
		name = this.name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setBuffer(int buffer) {
		buffer = this.buffer;
	}
	
	public int getBuffer() {
		return buffer;
	}
	
	public void setXYZ(String xyz) {  
		xyz = this.xyz;
	}

	public String getXYZ() {
		return xyz;
	}
	
	public String getKey() {
		return key;
	}
	
	private void updateInfo() {
		fm.datafile().set("Generators." + "G-" + key, name + ";" + buffer + ";" + xyz);
	}
}
