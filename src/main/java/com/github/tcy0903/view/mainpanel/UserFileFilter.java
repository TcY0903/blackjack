package com.github.tcy0903.view.mainpanel;

import java.io.File;

import javax.swing.filechooser.FileFilter;

/**
 * File filter which filter files with extends .user
 */
public class UserFileFilter extends FileFilter {
	/**
	 * Accept only files with extension ".user"
	 */
	@Override
	public boolean accept(File f) {
		if(f.isDirectory())
			return true;
		String ext = getExtension(f);
		if(ext==null) return false;
		if(ext.equals("user"))
			return true;
		return false;
	}
	
	/**
	 * Get file's extension
	 * @param f, file
	 * @return file's extension
	 */
	public String getExtension(File f) {
		String ext = null;
		String s = f.getName();
		int i = s.lastIndexOf(".");
		
		if(i>0 && i<s.length()-1) 
			ext = s.substring(i+1).toLowerCase();
		
		return ext;
	}

	/**
	 * Description of files .user
	 */
	@Override
	public String getDescription() {
		return "Black Jack user (*.user)";
	}

}
