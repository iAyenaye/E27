# Historical probe actions, executed inside the scratch X11 driver, not standalone.
# Labels name intended actions, not proof of the screen reached.
start(SPLIT, TAG);click(673,550);time.sleep(24);focus();click(502,356)
for n in '5 Return F1 5 F1 5'.split(): key(n);time.sleep(1.4)
time.sleep(15);key('F2');time.sleep(1);key('Down');time.sleep(.6);key('5');time.sleep(3);key('5');key('Right',1.8);time.sleep(2);key('Up',1.8);key('5');time.sleep(3);shot('play first');time.sleep(6);shot('play +6s');key('F2',.10);time.sleep(.8);shot('match pause')
key('Down',.085);time.sleep(.8);shot('down');key('5',.09);time.sleep(.8);shot('entry');time.sleep(4);shot('+4s');time.sleep(4);shot('+8s');key('F2',.09);time.sleep(1);shot('exit');grid(TAG+'-screens');stop()
