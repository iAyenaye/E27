# Historical probe actions, executed inside the scratch X11 driver, not standalone.
# Labels name intended actions, not proof of the screen reached.
start(SPLIT, TAG);click(673,550);time.sleep(24);focus();click(502,356)
for n in '5 Return F1 5 F1 5'.split(): key(n);time.sleep(1.4)
time.sleep(15);key('F2');time.sleep(1);key('Down');time.sleep(.6);key('5');time.sleep(3);key('5');key('Right',1.8);time.sleep(2);key('Up',1.8);key('5');time.sleep(3);shot('play first');time.sleep(6);shot('play +6s');key('F2');time.sleep(.8);shot('match pause')
key('Down');time.sleep(.7);shot('Down 1');key('Down');time.sleep(.7);shot('Down 2');key('5');time.sleep(.9);shot('Replay entry');time.sleep(2);shot('Replay +2s');time.sleep(3);shot('Replay +5s');time.sleep(3);shot('Replay +8s');key('F2');time.sleep(1);shot('Replay exit');grid(TAG+'-screen');stop()
