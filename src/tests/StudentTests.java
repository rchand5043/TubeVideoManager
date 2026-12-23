package tests;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Test;

import tubeVideosManager.Genre;
import tubeVideosManager.Playlist;
import tubeVideosManager.TubeVideosManager;
import tubeVideosManager.Video;

/**
 * 
 * You need student tests if you are asking for help during
 * office hours about bugs in your code. Feel free to use
 * tools available in TestingSupport.java
 * 
 * @author UMCP CS Department
 *
 */
public class StudentTests {

	@Test
	public void testPlaylistConstructors() {
		
		System.out.println("Testing Playlist Constructor Normal Case");
		Playlist p1 = new Playlist("PlaylistName");
		System.out.println(p1);
		
		System.out.println("Testing Playlist Constructor Blank input");
		try {
			Playlist p2 = new Playlist("   ");
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Blank Argument");
		}
		
		System.out.println("Test Constructor Null Input");
		try {
			String nullInput = null;
			Playlist p3 = new Playlist(nullInput);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Null Argument");
		}
		
		System.out.println("Testing Playlist Copy Constructor"
				+ "\nAdding 2 Titles to first playlist, then creating second playlist");
		p1.addToPlaylist("V1");
		p1.addToPlaylist("V2");
		Playlist p2 = new Playlist(p1);
		
		System.out.println("Printing playlist 2");
		System.out.println(p2);
	}
	
	@Test
	public void testPlaylistGetters() {
		
		System.out.println("Testing Playlist Get Name\nCreating playlist with "
				+ "name: PlaylistName");
		Playlist p1 = new Playlist("PlaylistName");
		System.out.println(p1.getName());
		
		System.out.println("Testing Playlist getVideoTitles\n Adding 4 videos");
		p1.addToPlaylist("Vid1");
		p1.addToPlaylist("Vid2");
		p1.addToPlaylist("Vid3");
		p1.addToPlaylist("Vid4");
		
		ArrayList<String> titles = p1.getPlaylistVideosTitles();
		System.out.println("Printing out titles from returned Playlist");
		for(int i = 0; i < titles.size(); i++) {
			System.out.println("Title: "+titles.get(i));
		}
		
	}
	
	@Test
	public void testPlaylistAdd() {
		
		System.out.println("Testing Add to Playlist, Adding 5 titles");
		Playlist p1 = new Playlist("VideoPlaylist");
		p1.addToPlaylist("Vid1");
		p1.addToPlaylist("Vid2");
		p1.addToPlaylist("Vid3");
		p1.addToPlaylist("Vid4");
		p1.addToPlaylist("Vid5");
		System.out.println("Printing Playlist Info");
		System.out.println(p1);
		
		System.out.println("Attempt to add blank title");
		try {
			p1.addToPlaylist("     ");
		} catch (IllegalArgumentException e) {
			System.out.println("Illegal Argument Exception Caught Successfully");
		}
		
		System.out.println("Attempt to add null title");
		try {
			String nullTitle = null;
			p1.addToPlaylist(nullTitle);
		} catch (IllegalArgumentException e) {
			System.out.println("Illegal Argument Exception Caught Successfully");
		}
	}
	
	@Test
	public void testPlaylistRemove() {
		
		System.out.println("Testing Playlist Remove \nFirst Add 10 titles");
		
		Playlist p1 = new Playlist("VideoPlaylist");
		for(int i = 0; i < 10; i++) {
			p1.addToPlaylist("Video Number "+i);
		}
		System.out.println("Printing Playlist Info Before Remove");
		System.out.println(p1);
		
		System.out.println("Now Removing First 3 Titles");
		p1.removeFromPlaylistAll("Video Number 0");
		p1.removeFromPlaylistAll("Video Number 1");
		p1.removeFromPlaylistAll("Video Number 2");
		
		System.out.println("Printing Playlist Info After Remove");
		System.out.println(p1);
	}
	
	@Test
	public void testVideoConstructors() {
		
		System.out.println("Testing Video Constructor: Normal Case");
		
		Video v1 = new Video("theTitle","www.someurl.com",3,Genre.Comedy);
		System.out.println("Printing first video...");
		System.out.println(v1);
		
		System.out.println("Attempting to Create Video with Invalid Title");
		try {
			Video v2 = new Video("   ","www.someurl.com",3,Genre.Comedy);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Blank Argument");
		}
		
		System.out.println("Attempting to Create Video with Invalid URL");
		try {
			Video v2 = new Video("Valid Title","      ",3,Genre.Comedy);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Blank Argument");
		}
		
		System.out.println("Attempting to Create Video with Invalid Duration");
		try {
			Video v2 = new Video("Valid Title","www.someurl.com",-24,Genre.Comedy);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Negative Argument");
		}
		
		System.out.println("Attempting to Create Video with Invalid Genre");
		try {
			Video v2 = new Video("Valid TItle","www.someurl.com",3, null);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Null Argument");
		}
		
		System.out.println("Testing Video Copy Constructor");
		Video v2 = new Video(v1);
		System.out.println("Printing Video 2 details...");
		System.out.println(v2);
	}
	
	@Test
	public void testVideoGetters() {
		
		System.out.println("Testing Video Getters");
		
		Video v1 = new Video("theTitle","www.someurl.com",3,Genre.Comedy);
		System.out.println("Printing first video...");
		System.out.println(v1);
		
		System.out.println("Printing Title\nExpect: theTitle\nReceived: ");
		System.out.println(v1.getTitle());
		
		System.out.println("Printing Url\nExpect: www.someurl.com\nReceived: ");
		System.out.println(v1.getUrl());
		
		System.out.println("Printing Duration\nExpect: 3\nReceived: ");
		System.out.println(v1.getDurationInMinutes());
		
		System.out.println("Printing Genre\nExpect: Comedy\nReceived: ");
		System.out.println(v1.getGenre());
		
	}
	
	@Test
	public void testVideoAddGetComments() {
		
		System.out.println("Testing Video Add/Get Comments");
		Video v1 = new Video("theTitle","www.someurl.com",3,Genre.Comedy);
		
		System.out.println("Adding 2 comments");
		v1.addComments("Comment Number 1");
		v1.addComments("Comment Number 2");
		
		System.out.println("Printing comments");
		System.out.println(v1.getComments());
		
		System.out.println("Attempt to add invalid comments");
		
		try {
			v1.addComments("    ");
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Blank Argument");
		}
		
		try {
			String nullComment = null;
			v1.addComments(nullComment);
		}catch(IllegalArgumentException e) {
			System.out.println("Caught IllegalArgumentException : Null Argument");
		}
	}
	
	@Test
	public void testVideoCompareTo() {
		
		System.out.println("Testing Video CompareTo Method");
		
		Video v1 = new Video("theTitle","www.someurl.com",3,Genre.Comedy);
		Video v2 = new Video("NotTheSameTitle", "not a url", 32, Genre.Documentary);
		
		System.out.println("Print Video 1 Details");
		System.out.println(v1);
		
		System.out.println("Print Video 2 Details");
		System.out.println(v2);
		
		System.out.println("Printing CompareTo result, Should be >0");
		System.out.println(v1.compareTo(v2));
		
		System.out.println("Creating third Video");
		Video v3 = new Video("ZanyVideo", "not a url", 23, Genre.Documentary);
		System.out.println("Printing Video 3 Details");
		System.out.println(v3);
		
		System.out.println("Printing compareTo result, comparing first and third"
				+ " videos\nExpect >0");
		System.out.println(v1.compareTo(v3));
	}
	
	@Test
	public void testVideoEquals() {
		
		System.out.println("Testing Video Equals Method");
		Video v1 = new Video("theTitle","www.someurl.com",3,Genre.Comedy);
		Video v2 = new Video("Not the same title", "not a url", 32, Genre.Documentary);
		
		System.out.println("Print Video 1 Details");
		System.out.println(v1);
		
		System.out.println("Print Video 2 Details");
		System.out.println(v2);
		
		System.out.println("Printing whether equal or not, Expect: False");
		System.out.println(v1.equals(v2));
		
		System.out.println("Creating third Video");
		Video v3 = new Video("theTitle", "not a url", 23, Genre.Documentary);
		System.out.println("Printing Video 3 Details");
		System.out.println(v3);
		
		System.out.println("Printing whether first and third video "
				+ "equal or not, Expect: True");
		System.out.println(v1.equals(v3));
	}
	
	@Test
	public void testManagerAddVidToDBandGetAllVidsinDB() {
		
		System.out.println("Testing Manager AddVideoToDB and GetVidsInDB");
		
		System.out.println("Creating manager");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding Valid Video to DB");
		m1.addVideoToDB("theTitle","www.someurl.com",3,Genre.Comedy);
		
		System.out.println("Printing out videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Attempting to add videos with invalid parameters");
		
		try {
			m1.addVideoToDB("  ", "   ", -4, null);
		}catch(IllegalArgumentException e) {
			System.out.println("Successfully Caught IllegalArgumentException");
			System.out.println("Printing DB");
			System.out.println(m1.getAllVideosInDB());
		}
		
		System.out.println("Adding 3 more Videos to DB");
		m1.addVideoToDB("A Valid Title", "youtube.com/hi", 10, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye", 4, Genre.FilmAnimation);
		m1.addVideoToDB("A Sane Title", "youtube.com/idk", 16, Genre.Documentary);
		
		System.out.println("Printing All Videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
	}
	
	@Test
	public void testManagerAddVidToPlaylist() {
		
		System.out.println("Testing Manager AddVideoToPlaylist");
		
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding playlist: Play1\nAdding Video: Vid1");
		m1.addPlaylist("Play1");
		m1.addVideoToDB("Vid1", "someurl.com", 13, Genre.Comedy);
		
		System.out.println("Attempt to add nonexistent Video to nonexistent Playlist");
		System.out.println("Expect: false \n Received:");
		System.out.println(m1.addVideoToPlaylist("hi", "bye"));
		
		System.out.println("Attempt to add nonexistent Video to Play1");
		System.out.println("Expect: false \n Received:");
		System.out.println(m1.addVideoToPlaylist("hi", "Play1"));
		
		System.out.println("Attempt to add Vid1 to nonexistent Playlist");
		System.out.println("Expect: false \n Received:");
		System.out.println(m1.addVideoToPlaylist("Vid1", "bye"));
		
		System.out.println("Attempt to add Vid1 to Play1");
		System.out.println("Expect: true \n Received:");
		System.out.println(m1.addVideoToPlaylist("Vid1", "Play1"));
		
		System.out.println("Attempt to add Invalid Video to Invalid Playlist");
		System.out.println("Expect: false \n Received:");
		System.out.println(m1.addVideoToPlaylist("  ", "   "));
	}
	
	@Test
	public void testManagerAddPlaylist() {
		
		System.out.println("Testing Manager Add Playlist");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding 2 Valid, Unique Playlists\nExpect:\n true"
				+ "\ntrue\nReceived:");
		
		System.out.println(m1.addPlaylist("playlist1"));
		System.out.println(m1.addPlaylist("playlist2"));
		
		System.out.println("Attempt to add repeat name\nExpect:\nfalse\nReceived:");
		System.out.println(m1.addPlaylist("playlist1"));
		
		System.out.println("Attempt to add invalid playlist name");
		System.out.println("Expect: IllegalArgumentException");
		
		try {
			m1.addPlaylist("   ");
		}catch(IllegalArgumentException e) {
			System.out.println("Exception successfully caught");
		}
		
	}
	
	@Test
	public void testManagerAddComments() {
		
		System.out.println("Testing Manager AddComments");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding some videos...");
		m1.addVideoToDB("A Valid Title", "youtube.com/hi", 10, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye", 4, Genre.FilmAnimation);
		
		System.out.println("Printing All Videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Adding comments to first video, valid comments");
		System.out.println("Expect: true\nReceived: ");
		
		System.out.println(m1.addComments("A Valid Title", "Comments1"));
		
		System.out.println("Adding invalid comments to first video");
		
		System.out.println("Expect: false\nReceived: ");
		System.out.println(m1.addComments("A Valid Title", null));
		
		System.out.println("Attempting to add valid comment to Video not in DB");
		System.out.println("Expect: false \n Received: ");
		System.out.println(m1.addComments("notExist", "ValidComment"));
		
		System.out.println("Add invalid comment to nonexistent video");
		System.out.println("Expect: false \nReceived: ");
		System.out.println(m1.addComments("random", null));
	}
	
	@Test
	public void testManagerGetPlaylistandFindPlaylistInternal() {
		
		System.out.println("Testing Manager GetPlaylist (UsesFindPlaylistInternal)");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding playlists...");
		
		m1.addPlaylist("hi");
		m1.addPlaylist("PlaylistName");
		m1.addPlaylist("AnotherPlaylist");
		m1.addPlaylist("Craxy");
		
		System.out.println("Printing Playlist Names");
		String[] names = m1.getPlaylistsNames();
		for(String name:names) {
			System.out.println(name);
		}
		
		System.out.println("Attempt to get invalid playlist");
		try {
			m1.getPlaylist("  ");
			
		}catch(IllegalArgumentException e) {
			System.out.println("IllegalArgumentException caught successfully");
		}
		
		System.out.println("Getting first playlist");
		System.out.println(m1.getPlaylist("hi"));
		
		System.out.println("Attempt to get name not in DB\nExpect: null\nReceived:");
		System.out.println(m1.getPlaylist("Random"));
	}
	
	@Test
	public void testManagerGetPlaylistsNames() {
		
		System.out.println("Testing Manager getPlaylistsNames");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding 4 playlists");
		m1.addPlaylist("hi");
		m1.addPlaylist("PlaylistName");
		m1.addPlaylist("AnotherPlaylist");
		m1.addPlaylist("Craxy");
		
		System.out.println("Printing all names");
		String[] names = m1.getPlaylistsNames();
		for(String name:names) {
			System.out.println(name);
		}
	}
	
	@Test
	public void testManagerFindVideo() {
		
		System.out.println("Testing Manager FIndVideo");
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding some videos...");
		m1.addVideoToDB("A Valid Title", "youtube.com/hi", 10, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye", 4, Genre.FilmAnimation);
		
		System.out.println("Printing All Videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Attempt to find second video");
		System.out.println("Expect: true\nReceived:");
		System.out.println(m1.findVideo("A Crazy Title").getTitle().equals("A Crazy Title"));
		
		System.out.println("Attempt to find invalid video");
		try {
			m1.findVideo("   ");
		}catch(IllegalArgumentException e) {
			System.out.println("Successfully caught exception");
		}
		
		System.out.println("Attempt to find nonexistent video");
		System.out.println("Expect: null\nReceived:");
		System.out.println(m1.findVideo("somethingRandom"));
	}
	
	@Test
	public void testManagerSearchVideo() {
		
		System.out.println("Testing Manager Search Video");
		
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding some videos...");
		m1.addVideoToDB("A Valid Title", "youtube.com/hi", 10, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye", 4, Genre.FilmAnimation);
		m1.addVideoToDB("Vid1", "someurl.com", 13, Genre.Comedy);
		m1.addVideoToDB("A Sane Title", "youtube.com/idk", 16, Genre.Documentary);
		m1.addVideoToDB("A Valid Title", "youtube.com/hi5", 15, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye7", 42, Genre.FilmAnimation);
		
		System.out.println("Printing All Videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Attempt to search with all null parameters"
				+ "\nExpect all titles in playlist");
		System.out.println((m1.searchForVideos("p1", null, -5, null)).getPlaylistVideosTitles());
		
		System.out.println("Attempt to search for all null except comedy genre");
		System.out.println((m1.searchForVideos("p1", null, -5, Genre.Comedy)).getPlaylistVideosTitles());
		
		System.out.println("Attempt to search for videos of Max Duration 15 Min");
		System.out.println((m1.searchForVideos("p1", null, 15, null)).getPlaylistVideosTitles());
		
		System.out.println("Attempt to search for the title 'A Crazy Title'");
		System.out.println((m1.searchForVideos("p1", "A Crazy Title", -1, null)).getPlaylistVideosTitles());
		
		System.out.println("Attempt to search for both the title 'A Valid Title' and Comedy Genre");
		System.out.println((m1.searchForVideos("p1", "A Valid Title", -1, Genre.Comedy)).getPlaylistVideosTitles());
	}
	
	
	@Test
	public void testManagerClear() {
		
		System.out.println("Testing Manager Clear Method");
		
		TubeVideosManager m1 = new TubeVideosManager();
		
		System.out.println("Adding some videos...");
		m1.addVideoToDB("A Valid Title", "youtube.com/hi", 10, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye", 4, Genre.FilmAnimation);
		m1.addVideoToDB("Vid1", "someurl.com", 13, Genre.Comedy);
		m1.addVideoToDB("A Sane Title", "youtube.com/idk", 16, Genre.Documentary);
		m1.addVideoToDB("A Valid Title", "youtube.com/hi5", 15, Genre.Comedy);
		m1.addVideoToDB("A Crazy Title", "youtube.com/bye7", 42, Genre.FilmAnimation);
		
		System.out.println("Adding some playlists...");
		m1.addPlaylist("hello");
		m1.addPlaylist("Goodbye");
		m1.addPlaylist("Number3");
		m1.addPlaylist("LastOne");
		
		System.out.println("Printing All Videos in DB");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Printing All Playlists in DB");
		String[] names = m1.getPlaylistsNames();
		for(String name:names) {
			System.out.println(name);
		}
		
		System.out.println("Clearing Databases...");
		m1.clearDatabase();
		
		System.out.println("Printing All Videos in DB After Clear");
		System.out.println(m1.getAllVideosInDB());
		
		System.out.println("Printing All Playlists in DB after Clear");
		String[] names2 = m1.getPlaylistsNames();
		for(String name:names2) {
			System.out.println(name);
		}
	}
}
