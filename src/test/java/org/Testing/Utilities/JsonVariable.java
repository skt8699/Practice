package org.Testing.Utilities;

import java.util.regex.Pattern;

public class JsonVariable 
{
public static String jsonvariablereplacement(String data,String KeyName, String KeyValue)
{
	data=data.replaceAll(Pattern.quote("{{"+KeyName+"}}"),KeyValue);
	return data;
}
}


