#!/usr/bin/perl
use strict;
use warnings;
use JSON;
use Data::Dumper;

# Baca input JSON dari Java
local $/; 
my $json_text = <STDIN>;

print "=" x 50 . "\n";
print " KERTEKSCAN v3.0 - JSON PARSER \n";
print "=" x 50 . "\n";

# Decode JSON
my $data = eval { decode_json($json_text) };
if ($@) {
    print "\e[31m[!] Gagal parse JSON. Output Java mungkin tidak valid.\e[0m\n";
    print $json_text;
    exit;
}

# Print Informasi Utama
print "\e[33m[*] Target: \e[0m" . $data->{target} . "\n";
print "\e[33m[*] Status: \e[0m" . $data->{status_code} . "\n";
print "\e[33m[*] Final URL: \e[0m" . $data->{final_url} . "\n";

# Print Header (Warna-warni)
print "\n\e[36m--- HEADERS ---\e[0m\n";
foreach my $key (keys %{$data->{headers}}) {
    my $val = $data->{headers}->{$key};
    
    # Highlight header keamanan
    if ($key =~ /^(Server|X-Powered-By)$/i) {
        print "\e[31m[LEAK]   $key: $val\e[0m\n"; # Merah (Info bocor)
    } elsif ($key =~ /^(Strict-Transport-Security|Content-Security-Policy|X-Frame-Options|X-Content-Type-Options)$/i) {
        print "\e[32m[SECURE] $key: $val\e[0m\n"; # Hijau (Aman)
    } else {
        print "[INFO]   $key: $val\n";
    }
}

# Print Body
print "\n\e[36m--- BODY SNIPPET ---\e[0m\n";
print $data->{body_snippet};
print "\n" . "=" x 50 . "\n";
