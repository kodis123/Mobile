package com;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping(value="/get")
public String get() {
		return "Hello World";
	}

@GetMapping(value="kodis")
public String name() {
	return "Millioner";
}
@GetMapping(value="getname/{Name}")
public String getname(@PathVariable String Name) {
	return "Hello"+Name;
}
@GetMapping(value="num/{a}/{b}")
public String num(@PathVariable int a,@PathVariable int b) {
	if(a>b&&b<a) {
		return a+"isMax";
	}
	else {
		return b+"isMax";
	}
}
@GetMapping(value="prime/{a}")
public String prime(@PathVariable int a) {
	boolean isprime=true;
	for(int i=2;i<a;i++) {
		if(a%i==0) {
			isprime=false;
		}
	}
	if(isprime==true) {
		return "Prime Number";
	}
	else {
		return "Not a Prime Number";
	}
}
@GetMapping(value="reverse/{a}")
public String reverse(@PathVariable String a) {
	String rev=" ";
	for(int i=a.length()-1;i>=0;i--) {
		rev= rev+a.charAt(i);
	}
	return "Reversed Word"+rev;
}
//@GetMapping(value="primeN/{a}")
//public String primeN(@PathVariable int a) {
//	for(int i=1;i<a;i++) {
//		boolean isprime=true;
//		for(int j=2;j<i;j++) {
//			if(i%j==0) {	
//				isprime=false;
//			}
//		}
//		if(isprime==true) {
//	}
//		return i+"the Numbers";
//}
//}

@GetMapping(value="/Access")
public String getaccess(@RequestParam String username,@RequestParam String password) {
	if(username.equals("Onesoft")&& password.equals("onesoft@9040")) {
		return "Access Accept";
	}
	else {
		return "Access Denied";
	}
}
@GetMapping(value="/Same")
public String namesame(@RequestParam String a) {
	int b=a.length()-1;
	if(a.charAt(0)==(a.charAt(b))) {
		return "StartWith"+a.charAt(0)+"EndsWith"+a.charAt(b);
	}
		else {
			return "StartWith"+a.charAt(0)+"EndsWith"+a.charAt(b);
		}
	}
@GetMapping(value="/Object")
public List<Mobile> obj(@RequestBody List<Mobile> a) {
	return a;	
}
@GetMapping(value="/Max")
 public Integer max(@RequestBody List<Mobile> b) {
  return b.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
}
@GetMapping(value="/MaxV")
public Mobile value(@RequestBody List<Mobile> c) {
	return c.stream().max(Comparator.comparing(Mobile::getPrice)).get();
}
@GetMapping(value="/MaxO")
public List<Mobile> del(@RequestBody List<Mobile> d) {
	return  d.stream().filter(x->x.getPrice()>25000).collect(Collectors.toList());
}
 @GetMapping(value="/In")
public int num(@RequestParam List<Integer> e){
	 int sum=0; 
	 for(int i=0;i<=e.size();i++) {
		sum=sum+e.get(i);
	 }
	return sum;
}
 @GetMapping(value="/map")
 public List<String> clr(@RequestBody List<Mobile> v) {
	 return v.stream().map(z->z.getColor()).collect(Collectors.toList());
 }
 @GetMapping(value="count")
 public Long cun(@RequestBody List<Mobile> c) {
	 return c.stream().map(v->v.getPrice()).count();
 }
}
