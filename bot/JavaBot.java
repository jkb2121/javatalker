import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.*;
import java.net.*;
import java.util.*;


public class JavaBot {
        String version = "0.2.7";
        String updated = "07/24/2004";
        String updatedby = "Jkb";
        String filename = "";
                
	public Socket socket;
	public BufferedReader in;
	public PrintWriter out;

        String server=null;
        int port=0;
	String username=null;
	String password=null;
	String killphrase=null;
        String goodbyephrase=null;
        String master=null;
		
	StringTokenizer st=null;
	String[] stimulus;
	String[] response;
	String[] tstring;
        boolean spammer=false;        
        
	public JavaBot(String filename) {
		this.filename = filename;
                InetAddress inet=null;
		int i;
		
		readXMLConfig();
		
		try {
			inet = InetAddress.getByName(server);
		}
		catch (Exception e) {
			System.out.println("Could not Locate the Server: "+server);
			e.printStackTrace();
		}
		
		try {
			socket = new Socket(inet,port);
                        //socket.setSoTimeout(60000); 
		}
		catch (Exception e) {
			System.out.println("Exception Opening Socket");
			e.printStackTrace();
		}
		
		try {
			in = new BufferedReader(new InputStreamReader (socket.getInputStream()));
		}
		catch (Exception e) {
			System.out.println("Exception Opening BufferedReader");
			e.printStackTrace();
		}	
	
		try {
			out = new PrintWriter(new BufferedWriter (new OutputStreamWriter(socket.getOutputStream())),true);
		}
		catch (Exception e) {
			System.out.println("Exception Opening PrintWriter");
			e.printStackTrace();
		}
		
		String buffer = "";
		String output = "";
		String othername="";
                boolean quiet=false;
                int option = 0;
                				
	
		long counter=0;
		try {
			out.println(username);
                        Thread.sleep(1000);
			out.println(password);
                        Thread.sleep(1000);
			out.println("; ;)");
                        Thread.sleep(1000);
                        String word = "";
                        String newbuffer = "";
			while (true) {
                                counter++;
                                if (spammer==true) {
                                    out.println(""+counter+". Spam! Wonderful Spam!");
                                    continue;
                                }    
                                
                                
				if ((in.ready()) && (quiet==false)) {
					buffer = in.readLine();
                                        newbuffer = "";
					if (buffer.length()<=4) continue;
					
					buffer = buffer.toLowerCase();
					                                        
                                        st = new StringTokenizer(buffer, " ");
                                        while (st.hasMoreTokens()) {
                                            word = st.nextToken();
                                            newbuffer = newbuffer + " " + stripshit(word);
                                        }
                                        buffer = newbuffer;
                                        System.out.println("ReadLine: "+buffer);
                                        
                                        st = new StringTokenizer(buffer, " ");
                                        if (st.hasMoreTokens()) {
                                            othername = st.nextToken();
                                            if (othername.equals("->")) othername = st.nextToken();
                                        }
                                        if (othername.equals(username)) continue;
                                        if (othername.equals("you")) continue;
                                        
                                        
                                        if ((buffer.indexOf(master)!=-1) 
                                            && (buffer.indexOf("tells")!=-1) 
                                            && (buffer.indexOf("readxmlconfig") != -1)) {

                                            option = 1;
                                            quiet = true;
                                            continue;
                                        }
                                        
                                        if ((buffer.indexOf("version")!=-1) && (buffer.indexOf("tells")!=-1)) {
                                            option = 2;
                                            quiet = true;
                                            continue;
                                        }
                                        
                                        if (quiet==true) continue;
                                       
                                        
                                        for (i=0; i<stimulus.length; ++i) {
						if (buffer.indexOf(stimulus[i].toLowerCase()) != -1) {
                                                        System.out.println("Found Trigger "+i+" stimulus="+stimulus[i]);
                                                                                                                
                                                        //System.out.println("OutLoop: othername="+othername);
							output = response[i];
							output = output.replaceAll("%U", othername);
                                                        output = output.replaceAll("%B", username);
							out.println(output);
                                                        Thread.sleep(300);
						}
					}
					
					if (buffer.indexOf(killphrase) != -1) {
						out.println(goodbyephrase);
                                                Thread.sleep(300);
                                                out.println(".q");
                                                Thread.sleep(300);
						break;
					}
				}
                                else {
                                    
                                    //if (!in.ready()) {
                                    //    if (socket.isBound()) { System.out.println("Socket is Bound"); }
                                    //    if (socket.isClosed()) { System.out.println("Socket is Closed"); }
                                    //    if (socket.isConnected()) { System.out.println("Socket is Connected"); }
                                    //    if (socket.isInputShutdown()) { System.out.println("Socket Input is Shut Down"); }
                                    //    if (socket.isOutputShutdown()) { System.out.println("Socket Output is Shut Down"); }                                    
                                    //    if (socket.getPort() > 0) { System.out.println("Socket Port is "+socket.getPort()); }
                                    //    if (socket.getRemoteSocketAddress()==null) {
                                    //       System.out.println("Null Remote Socket Address!");
                                    //    }
                                    //    System.out.println("Socket Timeout is: "+socket.getSoTimeout());
                                    //    Thread.sleep(300);
                                    
                                    //    if (in.readLine()==null) {
                                    //       socket.close();
                                    //       break;    
                                    //    }
                                    //}
                                        
                                    if (spammer==true) {
                                        out.println(""+counter+". Spam! Wonderful Spam!");
                                    }   
                                    
                                }
			 
                                
                                if ((quiet==true) && (option==1)) {                                
                                    String boss = master;
                                    out.println(".t "+boss+" Re-Reading XML Configuration...");
                                    readXMLConfig();
                                    
                                    out.println(".t "+boss+" Server: "+server+", Port: "+port);
                                    Thread.sleep(300);
                                    out.println(".t "+boss+" Master: "+master);
                                    Thread.sleep(300);
                                    out.println(".t "+boss+" Killphrase: "+killphrase);
                                    Thread.sleep(300);
                                    out.println(".t "+boss+" Goodbye Phrase: "+goodbyephrase);
                                    Thread.sleep(300);
                                    out.println(".t "+boss+" Total Triggers: "+stimulus.length);
                                    Thread.sleep(300);
                                    
                                    
                                    out.println(".t "+boss+" ----------------------------");
                                    Thread.sleep(300);
                                    for (i=0; i<stimulus.length; ++i) {
                                        Thread.sleep(300);
                                        out.println(".t "+boss+" "+i+".) "+stimulus[i]+" -> "+response[i]+" *");                                                
                                    }
                                    out.println(".t "+boss+" ----------------------------");
                                    if (i==stimulus.length) { quiet=false; option = 0; boss=""; }
                                }
                                
                                if ((quiet==true) && (option==2)) {                                
                                    out.println(".t "+othername+" ----------------------");
                                    Thread.sleep(300);
                                    out.println(".t "+othername+"    JavaBot version "+version);
                                    Thread.sleep(300);
                                    out.println(".t "+othername+"    By Jeffrey K. Brown");
                                    Thread.sleep(300);
                                    out.println(".t "+othername+"    Updated: "+updated);
                                    Thread.sleep(300);
                                    out.println(".t "+othername+"    Updated By: "+updatedby);
                                    Thread.sleep(300);
                                    out.println(".t "+othername+" ----------------------");
                                    Thread.sleep(300);
                                    quiet=false; option=0;
                                }

                                
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}

		
		
		
		try {
			out.close();
			in.close();
			socket.close();
		}
		catch (Exception e) {
			System.out.println("Error Closing up shop...");
			e.printStackTrace();
		}
		

	}
	
        public String stripshit (String input) {
            String word = "";
            StringBuffer sb = new StringBuffer(input);
            char c = ' ';
            Character cc = new Character(c);
            int i;
            String retval = "";
            StringTokenizer st = null;
            
            for (i=0; i<sb.length(); ++i) {
                c = sb.charAt(i);
                int v = c;
                boolean check=false;
                
                // This is the range of Printable Characters
                if ((v < 32) || (v> 126)) {
                    sb.setCharAt(i,' ');
                }
                int len = sb.length();
                
                if (c == '[') {
                    for (int j=0; j<6; ++j) {
                        if (i+j >= len) break;
                        //System.out.println("Check "+sb+": c = "+c+", sb.charAt(i+j)="+sb.charAt(i+j)+"  i:"+i+" j:"+j+" Pos:"+(i+j));
                        if (sb.charAt(i+j)=='m') {
                            check=true;
                            break;
                        }
                    }
                    
                    
                    if (check==true) {                    
                        for (int j=i; j<sb.length(); ++j) {
                            //System.out.println("Clean "+sb+": c = "+c+", sb.charAt(j)="+sb.charAt(j)+"  i:"+i+" j:"+j+" Pos:"+(i+j));
                            if (sb.charAt(j) == 'm') {
                                sb.setCharAt(j,' ');
                                break;
                            }
                            else {
                                sb.setCharAt(j,' ');
                            }
                        }
                        check=false;
                    }
                }
                
               
            }
            
            word = (sb.toString()).trim();
            st = new StringTokenizer(word);
            while (st.hasMoreTokens()) {
                retval = retval + st.nextToken();
            }
            
            return retval;
        }
        
        
        
        
        
	
	public static void main (String[] args) {
		System.out.println("Starting JavaBot");
                
                String name="";
                if (args.length>0) System.out.println("0 -"+args[0]);
                
                if (args.length>1) System.out.println("1 -"+args[1]);
                if (args.length>2) System.out.println("2 -"+args[2]);
                if (args.length>3) System.out.println("3 -"+args[3]);
                if (args.length>4) System.out.println("4 -"+args[4]);
                
                if (args.length>0) name = args[0];
                else name = "JavaBot.xml";
                
		JavaBot jb = new JavaBot(name);

		System.out.println("Stopping JavaBot");
		

	}

	
	
	public boolean readXMLConfig() {
		stimulus = new String[0];
		response = new String[0];
                spammer=false;
                
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			//factory.setValidating(true);
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(new File(filename));
			Element root = document.getDocumentElement();

			System.out.println("Root Node: "+root.getTagName());
			root.normalize();

			Text text = null;
			
			// We start at the root node and read all the child nodes.
			// If we see a Child Node that we know how to deal with, we
			// call the method to draw that XShape.
			NodeList children = root.getChildNodes();
			for (int i=0; i<children.getLength(); ++i) {
				System.out.println("Child "+i);

				Node child = children.item(i);
				if (child instanceof Element) {
										
					
					text = (Text)child.getFirstChild();
					System.out.println ("ReadXMLConfig: " + ((Element) child).getTagName() +", " + text.getNodeValue());
					String tagname = ((Element) child).getTagName();
					String tagvalue = text.getNodeValue();
                                        
					if (tagname.equals("triggers")) {
						readTriggers(child);
					}
                                        else if (tagname.equals("spam")) {
                                            spammer = true;
                                            System.out.println("JavaBot is a Spammer");
                                        }                                        
					else if (tagname.equals("killphrase")) {
						killphrase = tagvalue.toLowerCase();
						System.out.println("Set Killphrase: "+killphrase);
					}
					else if (tagname.equals("username")) {
						username = tagvalue;
						System.out.println("Set Username: "+username);
					}
					
                                        else if (tagname.equals("server")) {
						server = tagvalue;
						System.out.println("Set Server: "+server);
					}
					else if (tagname.equals("port")) {
						port = new Integer(tagvalue).intValue();
						System.out.println("Set Port: "+port);
					}
					
                                        else if (tagname.equals("password")) {
						password = tagvalue;
						System.out.println("Set Password: "+password);
					}
                                        else if (tagname.equals("goodbye")) {
						goodbyephrase = tagvalue;
						System.out.println("Set Goodbye Phrase: "+goodbyephrase);
					}
                                        else if (tagname.equals("master")) {
						master = tagvalue;
						System.out.println("Set Master: "+master);
					}
					else {
						NodeList parts = child.getChildNodes();
						for (int j=0; j<parts.getLength(); ++j) {
							System.out.println("Sub-Child" + i+":"+j);

							Node subchild = parts.item(j);
							if (subchild instanceof Element) {
								text = (Text)subchild.getFirstChild();
								System.out.println ("Sub-Child: " + ((Element)subchild).getTagName() +", " + text.getNodeValue());
							}
							else {
								continue;
							}
						}
					}
				}
				else {
					continue;
				}
			}
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
			return true;
		}
		
		return false;
	}

	
	public void readTriggers(Node child) {
		Text text=null;
		NodeList parts = child.getChildNodes();
		
		for (int j=0; j<parts.getLength(); ++j) {
			
			System.out.println("ReadTriggers:" + j);
			Node subchild = parts.item(j);
			if (subchild instanceof Element) {
				text = (Text)subchild.getFirstChild();
				System.out.println ("ReadTriggers: " + ((Element)subchild).getTagName() +", " + text.getNodeValue());
				String tagname = ((Element)subchild).getTagName();
				if (tagname.equals("trigger")) {
					addTrigger(subchild);
				}
							}
			else {
				continue;
			}
		}
	}
	
	public void addTrigger(Node child) {
		Text text=null;
		NodeList parts = child.getChildNodes();
		
		String stim="";
		String resp="";
		int j=0;
		for (j=0; j<parts.getLength(); ++j) {

			System.out.println("ReadTrigger Add: "+j);
			Node subchild = parts.item(j);
			
			if (subchild instanceof Element) {
				text = (Text) subchild.getFirstChild();
				System.out.println("AddTrigger: "+ ((Element)subchild).getTagName() + " , " + text.getNodeValue());
				String tagname = ((Element)subchild).getTagName();
				String tagvalue = text.getNodeValue();
				
				if (tagname.equals("stimulus")) {
                                    stim = tagvalue;
                                    stim = stim.replaceAll("%B", username);
                                    
                                }
				if (tagname.equals("response")) {
                                    resp = tagvalue;
                                }
			}
		}
		
		if ((!stim.equals("")) && (!resp.equals(""))) {
			System.out.println("Stim: "+stim+"  Resp: "+resp);
			tstring = new String[stimulus.length+1];
			for (j=0; j<stimulus.length; ++j) {
				tstring[j] = stimulus[j];			
			}
			tstring[j] = stim;
			stimulus = tstring;
			
			tstring = new String[response.length+1];
			for (j=0; j<response.length; ++j) {
				tstring[j] = response[j];
			}
			tstring[j] = resp;
			response = tstring;
			tstring = null;
		}
		
	}
	
}


