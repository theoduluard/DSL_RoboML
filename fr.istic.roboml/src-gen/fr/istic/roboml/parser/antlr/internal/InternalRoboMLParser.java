package fr.istic.roboml.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import fr.istic.roboml.services.RoboMLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalRoboMLParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'let'", "'('", "','", "')'", "'{'", "'}'", "'entry'", "'number'", "'boolean'", "'Return'", "'var'", "'='", "'If'", "'Else'", "'Loop'", "'setSpeed'", "'in'", "'Unclock'", "'Clock'", "'Right'", "'Left'", "'Forward'", "'Backward'", "'or'", "'and'", "'=='", "'!='", "'>'", "'<'", "'+'", "'-'", "'*'", "'/'", "'getDistance'", "'getTimestamp'", "'true'", "'false'", "'cm'", "'m'", "'mm'", "'void'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__51=51;
    public static final int RULE_ID=5;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalRoboMLParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalRoboMLParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalRoboMLParser.tokenNames; }
    public String getGrammarFileName() { return "InternalRoboML.g"; }



     	private RoboMLGrammarAccess grammarAccess;

        public InternalRoboMLParser(TokenStream input, RoboMLGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "RoboML";
       	}

       	@Override
       	protected RoboMLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleRoboML"
    // InternalRoboML.g:64:1: entryRuleRoboML returns [EObject current=null] : iv_ruleRoboML= ruleRoboML EOF ;
    public final EObject entryRuleRoboML() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRoboML = null;


        try {
            // InternalRoboML.g:64:47: (iv_ruleRoboML= ruleRoboML EOF )
            // InternalRoboML.g:65:2: iv_ruleRoboML= ruleRoboML EOF
            {
             newCompositeNode(grammarAccess.getRoboMLRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRoboML=ruleRoboML();

            state._fsp--;

             current =iv_ruleRoboML; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRoboML"


    // $ANTLR start "ruleRoboML"
    // InternalRoboML.g:71:1: ruleRoboML returns [EObject current=null] : ( ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )? ( (lv_entryFunction_2_0= ruleEntryFunction ) ) ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )? ) ;
    public final EObject ruleRoboML() throws RecognitionException {
        EObject current = null;

        EObject lv_function_0_0 = null;

        EObject lv_function_1_0 = null;

        EObject lv_entryFunction_2_0 = null;

        EObject lv_function_3_0 = null;

        EObject lv_function_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:77:2: ( ( ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )? ( (lv_entryFunction_2_0= ruleEntryFunction ) ) ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )? ) )
            // InternalRoboML.g:78:2: ( ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )? ( (lv_entryFunction_2_0= ruleEntryFunction ) ) ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )? )
            {
            // InternalRoboML.g:78:2: ( ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )? ( (lv_entryFunction_2_0= ruleEntryFunction ) ) ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )? )
            // InternalRoboML.g:79:3: ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )? ( (lv_entryFunction_2_0= ruleEntryFunction ) ) ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )?
            {
            // InternalRoboML.g:79:3: ( ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )* )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==11) ) {
                int LA2_1 = input.LA(2);

                if ( (LA2_1==51) ) {
                    int LA2_2 = input.LA(3);

                    if ( ((LA2_2>=RULE_STRING && LA2_2<=RULE_ID)) ) {
                        alt2=1;
                    }
                }
                else if ( ((LA2_1>=18 && LA2_1<=19)) ) {
                    alt2=1;
                }
            }
            switch (alt2) {
                case 1 :
                    // InternalRoboML.g:80:4: ( (lv_function_0_0= ruleFunction ) ) ( (lv_function_1_0= ruleFunction ) )*
                    {
                    // InternalRoboML.g:80:4: ( (lv_function_0_0= ruleFunction ) )
                    // InternalRoboML.g:81:5: (lv_function_0_0= ruleFunction )
                    {
                    // InternalRoboML.g:81:5: (lv_function_0_0= ruleFunction )
                    // InternalRoboML.g:82:6: lv_function_0_0= ruleFunction
                    {

                    						newCompositeNode(grammarAccess.getRoboMLAccess().getFunctionFunctionParserRuleCall_0_0_0());
                    					
                    pushFollow(FOLLOW_3);
                    lv_function_0_0=ruleFunction();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRoboMLRule());
                    						}
                    						add(
                    							current,
                    							"function",
                    							lv_function_0_0,
                    							"fr.istic.roboml.RoboML.Function");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:99:4: ( (lv_function_1_0= ruleFunction ) )*
                    loop1:
                    do {
                        int alt1=2;
                        int LA1_0 = input.LA(1);

                        if ( (LA1_0==11) ) {
                            int LA1_1 = input.LA(2);

                            if ( (LA1_1==51) ) {
                                int LA1_2 = input.LA(3);

                                if ( ((LA1_2>=RULE_STRING && LA1_2<=RULE_ID)) ) {
                                    alt1=1;
                                }


                            }
                            else if ( ((LA1_1>=18 && LA1_1<=19)) ) {
                                alt1=1;
                            }


                        }


                        switch (alt1) {
                    	case 1 :
                    	    // InternalRoboML.g:100:5: (lv_function_1_0= ruleFunction )
                    	    {
                    	    // InternalRoboML.g:100:5: (lv_function_1_0= ruleFunction )
                    	    // InternalRoboML.g:101:6: lv_function_1_0= ruleFunction
                    	    {

                    	    						newCompositeNode(grammarAccess.getRoboMLAccess().getFunctionFunctionParserRuleCall_0_1_0());
                    	    					
                    	    pushFollow(FOLLOW_3);
                    	    lv_function_1_0=ruleFunction();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getRoboMLRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"function",
                    	    							lv_function_1_0,
                    	    							"fr.istic.roboml.RoboML.Function");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop1;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalRoboML.g:119:3: ( (lv_entryFunction_2_0= ruleEntryFunction ) )
            // InternalRoboML.g:120:4: (lv_entryFunction_2_0= ruleEntryFunction )
            {
            // InternalRoboML.g:120:4: (lv_entryFunction_2_0= ruleEntryFunction )
            // InternalRoboML.g:121:5: lv_entryFunction_2_0= ruleEntryFunction
            {

            					newCompositeNode(grammarAccess.getRoboMLAccess().getEntryFunctionEntryFunctionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_4);
            lv_entryFunction_2_0=ruleEntryFunction();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRoboMLRule());
            					}
            					set(
            						current,
            						"entryFunction",
            						lv_entryFunction_2_0,
            						"fr.istic.roboml.RoboML.EntryFunction");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:138:3: ( ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )* )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==11) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalRoboML.g:139:4: ( (lv_function_3_0= ruleFunction ) ) ( (lv_function_4_0= ruleFunction ) )*
                    {
                    // InternalRoboML.g:139:4: ( (lv_function_3_0= ruleFunction ) )
                    // InternalRoboML.g:140:5: (lv_function_3_0= ruleFunction )
                    {
                    // InternalRoboML.g:140:5: (lv_function_3_0= ruleFunction )
                    // InternalRoboML.g:141:6: lv_function_3_0= ruleFunction
                    {

                    						newCompositeNode(grammarAccess.getRoboMLAccess().getFunctionFunctionParserRuleCall_2_0_0());
                    					
                    pushFollow(FOLLOW_4);
                    lv_function_3_0=ruleFunction();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRoboMLRule());
                    						}
                    						add(
                    							current,
                    							"function",
                    							lv_function_3_0,
                    							"fr.istic.roboml.RoboML.Function");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:158:4: ( (lv_function_4_0= ruleFunction ) )*
                    loop3:
                    do {
                        int alt3=2;
                        int LA3_0 = input.LA(1);

                        if ( (LA3_0==11) ) {
                            alt3=1;
                        }


                        switch (alt3) {
                    	case 1 :
                    	    // InternalRoboML.g:159:5: (lv_function_4_0= ruleFunction )
                    	    {
                    	    // InternalRoboML.g:159:5: (lv_function_4_0= ruleFunction )
                    	    // InternalRoboML.g:160:6: lv_function_4_0= ruleFunction
                    	    {

                    	    						newCompositeNode(grammarAccess.getRoboMLAccess().getFunctionFunctionParserRuleCall_2_1_0());
                    	    					
                    	    pushFollow(FOLLOW_4);
                    	    lv_function_4_0=ruleFunction();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getRoboMLRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"function",
                    	    							lv_function_4_0,
                    	    							"fr.istic.roboml.RoboML.Function");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop3;
                        }
                    } while (true);


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRoboML"


    // $ANTLR start "entryRuleStatement"
    // InternalRoboML.g:182:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalRoboML.g:182:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalRoboML.g:183:2: iv_ruleStatement= ruleStatement EOF
            {
             newCompositeNode(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;

             current =iv_ruleStatement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalRoboML.g:189:1: ruleStatement returns [EObject current=null] : (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt ) ;
    public final EObject ruleStatement() throws RecognitionException {
        EObject current = null;

        EObject this_Return_0 = null;

        EObject this_VarDecl_1 = null;

        EObject this_VarAssign_2 = null;

        EObject this_If_3 = null;

        EObject this_Loop_4 = null;

        EObject this_SpeedSetter_5 = null;

        EObject this_Unclock_6 = null;

        EObject this_Clock_7 = null;

        EObject this_Right_8 = null;

        EObject this_Left_9 = null;

        EObject this_Forward_10 = null;

        EObject this_Backward_11 = null;

        EObject this_CallStmt_12 = null;



        	enterRule();

        try {
            // InternalRoboML.g:195:2: ( (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt ) )
            // InternalRoboML.g:196:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )
            {
            // InternalRoboML.g:196:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )
            int alt5=13;
            alt5 = dfa5.predict(input);
            switch (alt5) {
                case 1 :
                    // InternalRoboML.g:197:3: this_Return_0= ruleReturn
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getReturnParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Return_0=ruleReturn();

                    state._fsp--;


                    			current = this_Return_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:206:3: this_VarDecl_1= ruleVarDecl
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getVarDeclParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_VarDecl_1=ruleVarDecl();

                    state._fsp--;


                    			current = this_VarDecl_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:215:3: this_VarAssign_2= ruleVarAssign
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getVarAssignParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_VarAssign_2=ruleVarAssign();

                    state._fsp--;


                    			current = this_VarAssign_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalRoboML.g:224:3: this_If_3= ruleIf
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getIfParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_If_3=ruleIf();

                    state._fsp--;


                    			current = this_If_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalRoboML.g:233:3: this_Loop_4= ruleLoop
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getLoopParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_Loop_4=ruleLoop();

                    state._fsp--;


                    			current = this_Loop_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalRoboML.g:242:3: this_SpeedSetter_5= ruleSpeedSetter
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getSpeedSetterParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_SpeedSetter_5=ruleSpeedSetter();

                    state._fsp--;


                    			current = this_SpeedSetter_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalRoboML.g:251:3: this_Unclock_6= ruleUnclock
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getUnclockParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_Unclock_6=ruleUnclock();

                    state._fsp--;


                    			current = this_Unclock_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 8 :
                    // InternalRoboML.g:260:3: this_Clock_7= ruleClock
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getClockParserRuleCall_7());
                    		
                    pushFollow(FOLLOW_2);
                    this_Clock_7=ruleClock();

                    state._fsp--;


                    			current = this_Clock_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 9 :
                    // InternalRoboML.g:269:3: this_Right_8= ruleRight
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getRightParserRuleCall_8());
                    		
                    pushFollow(FOLLOW_2);
                    this_Right_8=ruleRight();

                    state._fsp--;


                    			current = this_Right_8;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 10 :
                    // InternalRoboML.g:278:3: this_Left_9= ruleLeft
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getLeftParserRuleCall_9());
                    		
                    pushFollow(FOLLOW_2);
                    this_Left_9=ruleLeft();

                    state._fsp--;


                    			current = this_Left_9;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 11 :
                    // InternalRoboML.g:287:3: this_Forward_10= ruleForward
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getForwardParserRuleCall_10());
                    		
                    pushFollow(FOLLOW_2);
                    this_Forward_10=ruleForward();

                    state._fsp--;


                    			current = this_Forward_10;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 12 :
                    // InternalRoboML.g:296:3: this_Backward_11= ruleBackward
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getBackwardParserRuleCall_11());
                    		
                    pushFollow(FOLLOW_2);
                    this_Backward_11=ruleBackward();

                    state._fsp--;


                    			current = this_Backward_11;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 13 :
                    // InternalRoboML.g:305:3: this_CallStmt_12= ruleCallStmt
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getCallStmtParserRuleCall_12());
                    		
                    pushFollow(FOLLOW_2);
                    this_CallStmt_12=ruleCallStmt();

                    state._fsp--;


                    			current = this_CallStmt_12;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleType"
    // InternalRoboML.g:317:1: entryRuleType returns [EObject current=null] : iv_ruleType= ruleType EOF ;
    public final EObject entryRuleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleType = null;


        try {
            // InternalRoboML.g:317:45: (iv_ruleType= ruleType EOF )
            // InternalRoboML.g:318:2: iv_ruleType= ruleType EOF
            {
             newCompositeNode(grammarAccess.getTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleType=ruleType();

            state._fsp--;

             current =iv_ruleType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleType"


    // $ANTLR start "ruleType"
    // InternalRoboML.g:324:1: ruleType returns [EObject current=null] : (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType ) ;
    public final EObject ruleType() throws RecognitionException {
        EObject current = null;

        EObject this_VoidType_0 = null;

        EObject this_NumberType_1 = null;

        EObject this_BooleanType_2 = null;



        	enterRule();

        try {
            // InternalRoboML.g:330:2: ( (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType ) )
            // InternalRoboML.g:331:2: (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType )
            {
            // InternalRoboML.g:331:2: (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType )
            int alt6=3;
            switch ( input.LA(1) ) {
            case 51:
                {
                alt6=1;
                }
                break;
            case 18:
                {
                alt6=2;
                }
                break;
            case 19:
                {
                alt6=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalRoboML.g:332:3: this_VoidType_0= ruleVoidType
                    {

                    			newCompositeNode(grammarAccess.getTypeAccess().getVoidTypeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_VoidType_0=ruleVoidType();

                    state._fsp--;


                    			current = this_VoidType_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:341:3: this_NumberType_1= ruleNumberType
                    {

                    			newCompositeNode(grammarAccess.getTypeAccess().getNumberTypeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_NumberType_1=ruleNumberType();

                    state._fsp--;


                    			current = this_NumberType_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:350:3: this_BooleanType_2= ruleBooleanType
                    {

                    			newCompositeNode(grammarAccess.getTypeAccess().getBooleanTypeParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_BooleanType_2=ruleBooleanType();

                    state._fsp--;


                    			current = this_BooleanType_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleType"


    // $ANTLR start "entryRuleDatatype"
    // InternalRoboML.g:362:1: entryRuleDatatype returns [EObject current=null] : iv_ruleDatatype= ruleDatatype EOF ;
    public final EObject entryRuleDatatype() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDatatype = null;


        try {
            // InternalRoboML.g:362:49: (iv_ruleDatatype= ruleDatatype EOF )
            // InternalRoboML.g:363:2: iv_ruleDatatype= ruleDatatype EOF
            {
             newCompositeNode(grammarAccess.getDatatypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDatatype=ruleDatatype();

            state._fsp--;

             current =iv_ruleDatatype; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDatatype"


    // $ANTLR start "ruleDatatype"
    // InternalRoboML.g:369:1: ruleDatatype returns [EObject current=null] : (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType ) ;
    public final EObject ruleDatatype() throws RecognitionException {
        EObject current = null;

        EObject this_NumberType_0 = null;

        EObject this_BooleanType_1 = null;



        	enterRule();

        try {
            // InternalRoboML.g:375:2: ( (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType ) )
            // InternalRoboML.g:376:2: (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType )
            {
            // InternalRoboML.g:376:2: (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==18) ) {
                alt7=1;
            }
            else if ( (LA7_0==19) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalRoboML.g:377:3: this_NumberType_0= ruleNumberType
                    {

                    			newCompositeNode(grammarAccess.getDatatypeAccess().getNumberTypeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_NumberType_0=ruleNumberType();

                    state._fsp--;


                    			current = this_NumberType_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:386:3: this_BooleanType_1= ruleBooleanType
                    {

                    			newCompositeNode(grammarAccess.getDatatypeAccess().getBooleanTypeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_BooleanType_1=ruleBooleanType();

                    state._fsp--;


                    			current = this_BooleanType_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatatype"


    // $ANTLR start "entryRuleExpression"
    // InternalRoboML.g:398:1: entryRuleExpression returns [EObject current=null] : iv_ruleExpression= ruleExpression EOF ;
    public final EObject entryRuleExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpression = null;


        try {
            // InternalRoboML.g:398:51: (iv_ruleExpression= ruleExpression EOF )
            // InternalRoboML.g:399:2: iv_ruleExpression= ruleExpression EOF
            {
             newCompositeNode(grammarAccess.getExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExpression=ruleExpression();

            state._fsp--;

             current =iv_ruleExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExpression"


    // $ANTLR start "ruleExpression"
    // InternalRoboML.g:405:1: ruleExpression returns [EObject current=null] : this_OrExpression_0= ruleOrExpression ;
    public final EObject ruleExpression() throws RecognitionException {
        EObject current = null;

        EObject this_OrExpression_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:411:2: (this_OrExpression_0= ruleOrExpression )
            // InternalRoboML.g:412:2: this_OrExpression_0= ruleOrExpression
            {

            		newCompositeNode(grammarAccess.getExpressionAccess().getOrExpressionParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_OrExpression_0=ruleOrExpression();

            state._fsp--;


            		current = this_OrExpression_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExpression"


    // $ANTLR start "entryRuleDistanceUnit"
    // InternalRoboML.g:423:1: entryRuleDistanceUnit returns [EObject current=null] : iv_ruleDistanceUnit= ruleDistanceUnit EOF ;
    public final EObject entryRuleDistanceUnit() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDistanceUnit = null;


        try {
            // InternalRoboML.g:423:53: (iv_ruleDistanceUnit= ruleDistanceUnit EOF )
            // InternalRoboML.g:424:2: iv_ruleDistanceUnit= ruleDistanceUnit EOF
            {
             newCompositeNode(grammarAccess.getDistanceUnitRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDistanceUnit=ruleDistanceUnit();

            state._fsp--;

             current =iv_ruleDistanceUnit; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDistanceUnit"


    // $ANTLR start "ruleDistanceUnit"
    // InternalRoboML.g:430:1: ruleDistanceUnit returns [EObject current=null] : (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters ) ;
    public final EObject ruleDistanceUnit() throws RecognitionException {
        EObject current = null;

        EObject this_Centimeters_0 = null;

        EObject this_Meters_1 = null;

        EObject this_Millimeters_2 = null;



        	enterRule();

        try {
            // InternalRoboML.g:436:2: ( (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters ) )
            // InternalRoboML.g:437:2: (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters )
            {
            // InternalRoboML.g:437:2: (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters )
            int alt8=3;
            switch ( input.LA(1) ) {
            case 48:
                {
                alt8=1;
                }
                break;
            case 49:
                {
                alt8=2;
                }
                break;
            case 50:
                {
                alt8=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalRoboML.g:438:3: this_Centimeters_0= ruleCentimeters
                    {

                    			newCompositeNode(grammarAccess.getDistanceUnitAccess().getCentimetersParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Centimeters_0=ruleCentimeters();

                    state._fsp--;


                    			current = this_Centimeters_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:447:3: this_Meters_1= ruleMeters
                    {

                    			newCompositeNode(grammarAccess.getDistanceUnitAccess().getMetersParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Meters_1=ruleMeters();

                    state._fsp--;


                    			current = this_Meters_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:456:3: this_Millimeters_2= ruleMillimeters
                    {

                    			newCompositeNode(grammarAccess.getDistanceUnitAccess().getMillimetersParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Millimeters_2=ruleMillimeters();

                    state._fsp--;


                    			current = this_Millimeters_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDistanceUnit"


    // $ANTLR start "entryRuleFunction"
    // InternalRoboML.g:468:1: entryRuleFunction returns [EObject current=null] : iv_ruleFunction= ruleFunction EOF ;
    public final EObject entryRuleFunction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFunction = null;


        try {
            // InternalRoboML.g:468:49: (iv_ruleFunction= ruleFunction EOF )
            // InternalRoboML.g:469:2: iv_ruleFunction= ruleFunction EOF
            {
             newCompositeNode(grammarAccess.getFunctionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFunction=ruleFunction();

            state._fsp--;

             current =iv_ruleFunction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFunction"


    // $ANTLR start "ruleFunction"
    // InternalRoboML.g:475:1: ruleFunction returns [EObject current=null] : (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )? otherlv_11= '}' ) ;
    public final EObject ruleFunction() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_11=null;
        EObject lv_type_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_parameter_4_0 = null;

        EObject lv_parameter_6_0 = null;

        EObject lv_statement_9_0 = null;

        EObject lv_statement_10_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:481:2: ( (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )? otherlv_11= '}' ) )
            // InternalRoboML.g:482:2: (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )? otherlv_11= '}' )
            {
            // InternalRoboML.g:482:2: (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )? otherlv_11= '}' )
            // InternalRoboML.g:483:3: otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )? otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getFunctionAccess().getLetKeyword_0());
            		
            // InternalRoboML.g:487:3: ( (lv_type_1_0= ruleType ) )
            // InternalRoboML.g:488:4: (lv_type_1_0= ruleType )
            {
            // InternalRoboML.g:488:4: (lv_type_1_0= ruleType )
            // InternalRoboML.g:489:5: lv_type_1_0= ruleType
            {

            					newCompositeNode(grammarAccess.getFunctionAccess().getTypeTypeParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_type_1_0=ruleType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getFunctionRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_1_0,
            						"fr.istic.roboml.RoboML.Type");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:506:3: ( (lv_name_2_0= ruleEString ) )
            // InternalRoboML.g:507:4: (lv_name_2_0= ruleEString )
            {
            // InternalRoboML.g:507:4: (lv_name_2_0= ruleEString )
            // InternalRoboML.g:508:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getFunctionAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_7);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getFunctionRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"fr.istic.roboml.RoboML.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getFunctionAccess().getLeftParenthesisKeyword_3());
            		
            // InternalRoboML.g:529:3: ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( ((LA10_0>=18 && LA10_0<=19)) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalRoboML.g:530:4: ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )*
                    {
                    // InternalRoboML.g:530:4: ( (lv_parameter_4_0= ruleParameter ) )
                    // InternalRoboML.g:531:5: (lv_parameter_4_0= ruleParameter )
                    {
                    // InternalRoboML.g:531:5: (lv_parameter_4_0= ruleParameter )
                    // InternalRoboML.g:532:6: lv_parameter_4_0= ruleParameter
                    {

                    						newCompositeNode(grammarAccess.getFunctionAccess().getParameterParameterParserRuleCall_4_0_0());
                    					
                    pushFollow(FOLLOW_9);
                    lv_parameter_4_0=ruleParameter();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getFunctionRule());
                    						}
                    						add(
                    							current,
                    							"parameter",
                    							lv_parameter_4_0,
                    							"fr.istic.roboml.RoboML.Parameter");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:549:4: (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )*
                    loop9:
                    do {
                        int alt9=2;
                        int LA9_0 = input.LA(1);

                        if ( (LA9_0==13) ) {
                            alt9=1;
                        }


                        switch (alt9) {
                    	case 1 :
                    	    // InternalRoboML.g:550:5: otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) )
                    	    {
                    	    otherlv_5=(Token)match(input,13,FOLLOW_5); 

                    	    					newLeafNode(otherlv_5, grammarAccess.getFunctionAccess().getCommaKeyword_4_1_0());
                    	    				
                    	    // InternalRoboML.g:554:5: ( (lv_parameter_6_0= ruleParameter ) )
                    	    // InternalRoboML.g:555:6: (lv_parameter_6_0= ruleParameter )
                    	    {
                    	    // InternalRoboML.g:555:6: (lv_parameter_6_0= ruleParameter )
                    	    // InternalRoboML.g:556:7: lv_parameter_6_0= ruleParameter
                    	    {

                    	    							newCompositeNode(grammarAccess.getFunctionAccess().getParameterParameterParserRuleCall_4_1_1_0());
                    	    						
                    	    pushFollow(FOLLOW_9);
                    	    lv_parameter_6_0=ruleParameter();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getFunctionRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"parameter",
                    	    								lv_parameter_6_0,
                    	    								"fr.istic.roboml.RoboML.Parameter");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop9;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_7=(Token)match(input,14,FOLLOW_10); 

            			newLeafNode(otherlv_7, grammarAccess.getFunctionAccess().getRightParenthesisKeyword_5());
            		
            otherlv_8=(Token)match(input,15,FOLLOW_11); 

            			newLeafNode(otherlv_8, grammarAccess.getFunctionAccess().getLeftCurlyBracketKeyword_6());
            		
            // InternalRoboML.g:583:3: ( ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )* )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( ((LA12_0>=RULE_STRING && LA12_0<=RULE_ID)||(LA12_0>=20 && LA12_0<=21)||LA12_0==23||(LA12_0>=25 && LA12_0<=26)||(LA12_0>=28 && LA12_0<=33)) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalRoboML.g:584:4: ( (lv_statement_9_0= ruleStatement ) ) ( (lv_statement_10_0= ruleStatement ) )*
                    {
                    // InternalRoboML.g:584:4: ( (lv_statement_9_0= ruleStatement ) )
                    // InternalRoboML.g:585:5: (lv_statement_9_0= ruleStatement )
                    {
                    // InternalRoboML.g:585:5: (lv_statement_9_0= ruleStatement )
                    // InternalRoboML.g:586:6: lv_statement_9_0= ruleStatement
                    {

                    						newCompositeNode(grammarAccess.getFunctionAccess().getStatementStatementParserRuleCall_7_0_0());
                    					
                    pushFollow(FOLLOW_11);
                    lv_statement_9_0=ruleStatement();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getFunctionRule());
                    						}
                    						add(
                    							current,
                    							"statement",
                    							lv_statement_9_0,
                    							"fr.istic.roboml.RoboML.Statement");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:603:4: ( (lv_statement_10_0= ruleStatement ) )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( ((LA11_0>=RULE_STRING && LA11_0<=RULE_ID)||(LA11_0>=20 && LA11_0<=21)||LA11_0==23||(LA11_0>=25 && LA11_0<=26)||(LA11_0>=28 && LA11_0<=33)) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalRoboML.g:604:5: (lv_statement_10_0= ruleStatement )
                    	    {
                    	    // InternalRoboML.g:604:5: (lv_statement_10_0= ruleStatement )
                    	    // InternalRoboML.g:605:6: lv_statement_10_0= ruleStatement
                    	    {

                    	    						newCompositeNode(grammarAccess.getFunctionAccess().getStatementStatementParserRuleCall_7_1_0());
                    	    					
                    	    pushFollow(FOLLOW_11);
                    	    lv_statement_10_0=ruleStatement();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getFunctionRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"statement",
                    	    							lv_statement_10_0,
                    	    							"fr.istic.roboml.RoboML.Statement");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_11=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getFunctionAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFunction"


    // $ANTLR start "entryRuleEntryFunction"
    // InternalRoboML.g:631:1: entryRuleEntryFunction returns [EObject current=null] : iv_ruleEntryFunction= ruleEntryFunction EOF ;
    public final EObject entryRuleEntryFunction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEntryFunction = null;


        try {
            // InternalRoboML.g:631:54: (iv_ruleEntryFunction= ruleEntryFunction EOF )
            // InternalRoboML.g:632:2: iv_ruleEntryFunction= ruleEntryFunction EOF
            {
             newCompositeNode(grammarAccess.getEntryFunctionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEntryFunction=ruleEntryFunction();

            state._fsp--;

             current =iv_ruleEntryFunction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEntryFunction"


    // $ANTLR start "ruleEntryFunction"
    // InternalRoboML.g:638:1: ruleEntryFunction returns [EObject current=null] : (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )? otherlv_8= '}' ) ;
    public final EObject ruleEntryFunction() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_8=null;
        EObject lv_voidtype_1_0 = null;

        EObject lv_statement_6_0 = null;

        EObject lv_statement_7_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:644:2: ( (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )? otherlv_8= '}' ) )
            // InternalRoboML.g:645:2: (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )? otherlv_8= '}' )
            {
            // InternalRoboML.g:645:2: (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )? otherlv_8= '}' )
            // InternalRoboML.g:646:3: otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )? otherlv_8= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_12); 

            			newLeafNode(otherlv_0, grammarAccess.getEntryFunctionAccess().getLetKeyword_0());
            		
            // InternalRoboML.g:650:3: ( (lv_voidtype_1_0= ruleVoidType ) )
            // InternalRoboML.g:651:4: (lv_voidtype_1_0= ruleVoidType )
            {
            // InternalRoboML.g:651:4: (lv_voidtype_1_0= ruleVoidType )
            // InternalRoboML.g:652:5: lv_voidtype_1_0= ruleVoidType
            {

            					newCompositeNode(grammarAccess.getEntryFunctionAccess().getVoidtypeVoidTypeParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_13);
            lv_voidtype_1_0=ruleVoidType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEntryFunctionRule());
            					}
            					set(
            						current,
            						"voidtype",
            						lv_voidtype_1_0,
            						"fr.istic.roboml.RoboML.VoidType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getEntryFunctionAccess().getEntryKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_14); 

            			newLeafNode(otherlv_3, grammarAccess.getEntryFunctionAccess().getLeftParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,14,FOLLOW_10); 

            			newLeafNode(otherlv_4, grammarAccess.getEntryFunctionAccess().getRightParenthesisKeyword_4());
            		
            otherlv_5=(Token)match(input,15,FOLLOW_11); 

            			newLeafNode(otherlv_5, grammarAccess.getEntryFunctionAccess().getLeftCurlyBracketKeyword_5());
            		
            // InternalRoboML.g:685:3: ( ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )* )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( ((LA14_0>=RULE_STRING && LA14_0<=RULE_ID)||(LA14_0>=20 && LA14_0<=21)||LA14_0==23||(LA14_0>=25 && LA14_0<=26)||(LA14_0>=28 && LA14_0<=33)) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalRoboML.g:686:4: ( (lv_statement_6_0= ruleStatement ) ) ( (lv_statement_7_0= ruleStatement ) )*
                    {
                    // InternalRoboML.g:686:4: ( (lv_statement_6_0= ruleStatement ) )
                    // InternalRoboML.g:687:5: (lv_statement_6_0= ruleStatement )
                    {
                    // InternalRoboML.g:687:5: (lv_statement_6_0= ruleStatement )
                    // InternalRoboML.g:688:6: lv_statement_6_0= ruleStatement
                    {

                    						newCompositeNode(grammarAccess.getEntryFunctionAccess().getStatementStatementParserRuleCall_6_0_0());
                    					
                    pushFollow(FOLLOW_11);
                    lv_statement_6_0=ruleStatement();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEntryFunctionRule());
                    						}
                    						add(
                    							current,
                    							"statement",
                    							lv_statement_6_0,
                    							"fr.istic.roboml.RoboML.Statement");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:705:4: ( (lv_statement_7_0= ruleStatement ) )*
                    loop13:
                    do {
                        int alt13=2;
                        int LA13_0 = input.LA(1);

                        if ( ((LA13_0>=RULE_STRING && LA13_0<=RULE_ID)||(LA13_0>=20 && LA13_0<=21)||LA13_0==23||(LA13_0>=25 && LA13_0<=26)||(LA13_0>=28 && LA13_0<=33)) ) {
                            alt13=1;
                        }


                        switch (alt13) {
                    	case 1 :
                    	    // InternalRoboML.g:706:5: (lv_statement_7_0= ruleStatement )
                    	    {
                    	    // InternalRoboML.g:706:5: (lv_statement_7_0= ruleStatement )
                    	    // InternalRoboML.g:707:6: lv_statement_7_0= ruleStatement
                    	    {

                    	    						newCompositeNode(grammarAccess.getEntryFunctionAccess().getStatementStatementParserRuleCall_6_1_0());
                    	    					
                    	    pushFollow(FOLLOW_11);
                    	    lv_statement_7_0=ruleStatement();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getEntryFunctionRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"statement",
                    	    							lv_statement_7_0,
                    	    							"fr.istic.roboml.RoboML.Statement");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop13;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_8=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getEntryFunctionAccess().getRightCurlyBracketKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEntryFunction"


    // $ANTLR start "entryRuleEString"
    // InternalRoboML.g:733:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalRoboML.g:733:47: (iv_ruleEString= ruleEString EOF )
            // InternalRoboML.g:734:2: iv_ruleEString= ruleEString EOF
            {
             newCompositeNode(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;

             current =iv_ruleEString.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalRoboML.g:740:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:746:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalRoboML.g:747:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalRoboML.g:747:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==RULE_STRING) ) {
                alt15=1;
            }
            else if ( (LA15_0==RULE_ID) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalRoboML.g:748:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:756:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleParameter"
    // InternalRoboML.g:767:1: entryRuleParameter returns [EObject current=null] : iv_ruleParameter= ruleParameter EOF ;
    public final EObject entryRuleParameter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParameter = null;


        try {
            // InternalRoboML.g:767:50: (iv_ruleParameter= ruleParameter EOF )
            // InternalRoboML.g:768:2: iv_ruleParameter= ruleParameter EOF
            {
             newCompositeNode(grammarAccess.getParameterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleParameter=ruleParameter();

            state._fsp--;

             current =iv_ruleParameter; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleParameter"


    // $ANTLR start "ruleParameter"
    // InternalRoboML.g:774:1: ruleParameter returns [EObject current=null] : ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) ) ;
    public final EObject ruleParameter() throws RecognitionException {
        EObject current = null;

        EObject lv_datatype_0_0 = null;

        AntlrDatatypeRuleToken lv_name_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:780:2: ( ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) ) )
            // InternalRoboML.g:781:2: ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) )
            {
            // InternalRoboML.g:781:2: ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) )
            // InternalRoboML.g:782:3: ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) )
            {
            // InternalRoboML.g:782:3: ( (lv_datatype_0_0= ruleDatatype ) )
            // InternalRoboML.g:783:4: (lv_datatype_0_0= ruleDatatype )
            {
            // InternalRoboML.g:783:4: (lv_datatype_0_0= ruleDatatype )
            // InternalRoboML.g:784:5: lv_datatype_0_0= ruleDatatype
            {

            					newCompositeNode(grammarAccess.getParameterAccess().getDatatypeDatatypeParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_6);
            lv_datatype_0_0=ruleDatatype();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getParameterRule());
            					}
            					set(
            						current,
            						"datatype",
            						lv_datatype_0_0,
            						"fr.istic.roboml.RoboML.Datatype");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:801:3: ( (lv_name_1_0= ruleEString ) )
            // InternalRoboML.g:802:4: (lv_name_1_0= ruleEString )
            {
            // InternalRoboML.g:802:4: (lv_name_1_0= ruleEString )
            // InternalRoboML.g:803:5: lv_name_1_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getParameterAccess().getNameEStringParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_name_1_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getParameterRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_1_0,
            						"fr.istic.roboml.RoboML.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleParameter"


    // $ANTLR start "entryRuleNumberType"
    // InternalRoboML.g:824:1: entryRuleNumberType returns [EObject current=null] : iv_ruleNumberType= ruleNumberType EOF ;
    public final EObject entryRuleNumberType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNumberType = null;


        try {
            // InternalRoboML.g:824:51: (iv_ruleNumberType= ruleNumberType EOF )
            // InternalRoboML.g:825:2: iv_ruleNumberType= ruleNumberType EOF
            {
             newCompositeNode(grammarAccess.getNumberTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNumberType=ruleNumberType();

            state._fsp--;

             current =iv_ruleNumberType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNumberType"


    // $ANTLR start "ruleNumberType"
    // InternalRoboML.g:831:1: ruleNumberType returns [EObject current=null] : ( () otherlv_1= 'number' ) ;
    public final EObject ruleNumberType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:837:2: ( ( () otherlv_1= 'number' ) )
            // InternalRoboML.g:838:2: ( () otherlv_1= 'number' )
            {
            // InternalRoboML.g:838:2: ( () otherlv_1= 'number' )
            // InternalRoboML.g:839:3: () otherlv_1= 'number'
            {
            // InternalRoboML.g:839:3: ()
            // InternalRoboML.g:840:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getNumberTypeAccess().getNumberTypeAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getNumberTypeAccess().getNumberKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNumberType"


    // $ANTLR start "entryRuleBooleanType"
    // InternalRoboML.g:854:1: entryRuleBooleanType returns [EObject current=null] : iv_ruleBooleanType= ruleBooleanType EOF ;
    public final EObject entryRuleBooleanType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBooleanType = null;


        try {
            // InternalRoboML.g:854:52: (iv_ruleBooleanType= ruleBooleanType EOF )
            // InternalRoboML.g:855:2: iv_ruleBooleanType= ruleBooleanType EOF
            {
             newCompositeNode(grammarAccess.getBooleanTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBooleanType=ruleBooleanType();

            state._fsp--;

             current =iv_ruleBooleanType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBooleanType"


    // $ANTLR start "ruleBooleanType"
    // InternalRoboML.g:861:1: ruleBooleanType returns [EObject current=null] : ( () otherlv_1= 'boolean' ) ;
    public final EObject ruleBooleanType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:867:2: ( ( () otherlv_1= 'boolean' ) )
            // InternalRoboML.g:868:2: ( () otherlv_1= 'boolean' )
            {
            // InternalRoboML.g:868:2: ( () otherlv_1= 'boolean' )
            // InternalRoboML.g:869:3: () otherlv_1= 'boolean'
            {
            // InternalRoboML.g:869:3: ()
            // InternalRoboML.g:870:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getBooleanTypeAccess().getBooleanTypeAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,19,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getBooleanTypeAccess().getBooleanKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBooleanType"


    // $ANTLR start "entryRuleReturn"
    // InternalRoboML.g:884:1: entryRuleReturn returns [EObject current=null] : iv_ruleReturn= ruleReturn EOF ;
    public final EObject entryRuleReturn() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReturn = null;


        try {
            // InternalRoboML.g:884:47: (iv_ruleReturn= ruleReturn EOF )
            // InternalRoboML.g:885:2: iv_ruleReturn= ruleReturn EOF
            {
             newCompositeNode(grammarAccess.getReturnRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleReturn=ruleReturn();

            state._fsp--;

             current =iv_ruleReturn; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleReturn"


    // $ANTLR start "ruleReturn"
    // InternalRoboML.g:891:1: ruleReturn returns [EObject current=null] : (otherlv_0= 'Return' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleReturn() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:897:2: ( (otherlv_0= 'Return' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalRoboML.g:898:2: (otherlv_0= 'Return' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:898:2: (otherlv_0= 'Return' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalRoboML.g:899:3: otherlv_0= 'Return' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,20,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getReturnAccess().getReturnKeyword_0());
            		
            // InternalRoboML.g:903:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:904:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:904:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:905:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getReturnAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getReturnRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReturn"


    // $ANTLR start "entryRuleVarDecl"
    // InternalRoboML.g:926:1: entryRuleVarDecl returns [EObject current=null] : iv_ruleVarDecl= ruleVarDecl EOF ;
    public final EObject entryRuleVarDecl() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarDecl = null;


        try {
            // InternalRoboML.g:926:48: (iv_ruleVarDecl= ruleVarDecl EOF )
            // InternalRoboML.g:927:2: iv_ruleVarDecl= ruleVarDecl EOF
            {
             newCompositeNode(grammarAccess.getVarDeclRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVarDecl=ruleVarDecl();

            state._fsp--;

             current =iv_ruleVarDecl; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleVarDecl"


    // $ANTLR start "ruleVarDecl"
    // InternalRoboML.g:933:1: ruleVarDecl returns [EObject current=null] : (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? ) ;
    public final EObject ruleVarDecl() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        EObject lv_datatype_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_expression_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:939:2: ( (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? ) )
            // InternalRoboML.g:940:2: (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? )
            {
            // InternalRoboML.g:940:2: (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? )
            // InternalRoboML.g:941:3: otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )?
            {
            otherlv_0=(Token)match(input,21,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getVarDeclAccess().getVarKeyword_0());
            		
            // InternalRoboML.g:945:3: ( (lv_datatype_1_0= ruleDatatype ) )
            // InternalRoboML.g:946:4: (lv_datatype_1_0= ruleDatatype )
            {
            // InternalRoboML.g:946:4: (lv_datatype_1_0= ruleDatatype )
            // InternalRoboML.g:947:5: lv_datatype_1_0= ruleDatatype
            {

            					newCompositeNode(grammarAccess.getVarDeclAccess().getDatatypeDatatypeParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_datatype_1_0=ruleDatatype();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getVarDeclRule());
            					}
            					set(
            						current,
            						"datatype",
            						lv_datatype_1_0,
            						"fr.istic.roboml.RoboML.Datatype");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:964:3: ( (lv_name_2_0= ruleEString ) )
            // InternalRoboML.g:965:4: (lv_name_2_0= ruleEString )
            {
            // InternalRoboML.g:965:4: (lv_name_2_0= ruleEString )
            // InternalRoboML.g:966:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getVarDeclAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_16);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getVarDeclRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"fr.istic.roboml.RoboML.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:983:3: (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==22) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalRoboML.g:984:4: otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) )
                    {
                    otherlv_3=(Token)match(input,22,FOLLOW_15); 

                    				newLeafNode(otherlv_3, grammarAccess.getVarDeclAccess().getEqualsSignKeyword_3_0());
                    			
                    // InternalRoboML.g:988:4: ( (lv_expression_4_0= ruleExpression ) )
                    // InternalRoboML.g:989:5: (lv_expression_4_0= ruleExpression )
                    {
                    // InternalRoboML.g:989:5: (lv_expression_4_0= ruleExpression )
                    // InternalRoboML.g:990:6: lv_expression_4_0= ruleExpression
                    {

                    						newCompositeNode(grammarAccess.getVarDeclAccess().getExpressionExpressionParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_expression_4_0=ruleExpression();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getVarDeclRule());
                    						}
                    						set(
                    							current,
                    							"expression",
                    							lv_expression_4_0,
                    							"fr.istic.roboml.RoboML.Expression");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVarDecl"


    // $ANTLR start "entryRuleVarAssign"
    // InternalRoboML.g:1012:1: entryRuleVarAssign returns [EObject current=null] : iv_ruleVarAssign= ruleVarAssign EOF ;
    public final EObject entryRuleVarAssign() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarAssign = null;


        try {
            // InternalRoboML.g:1012:50: (iv_ruleVarAssign= ruleVarAssign EOF )
            // InternalRoboML.g:1013:2: iv_ruleVarAssign= ruleVarAssign EOF
            {
             newCompositeNode(grammarAccess.getVarAssignRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVarAssign=ruleVarAssign();

            state._fsp--;

             current =iv_ruleVarAssign; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleVarAssign"


    // $ANTLR start "ruleVarAssign"
    // InternalRoboML.g:1019:1: ruleVarAssign returns [EObject current=null] : ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) ) ;
    public final EObject ruleVarAssign() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject lv_varCallExpr_0_0 = null;

        EObject lv_expression_2_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1025:2: ( ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) ) )
            // InternalRoboML.g:1026:2: ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:1026:2: ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) )
            // InternalRoboML.g:1027:3: ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) )
            {
            // InternalRoboML.g:1027:3: ( (lv_varCallExpr_0_0= ruleVarCallExpr ) )
            // InternalRoboML.g:1028:4: (lv_varCallExpr_0_0= ruleVarCallExpr )
            {
            // InternalRoboML.g:1028:4: (lv_varCallExpr_0_0= ruleVarCallExpr )
            // InternalRoboML.g:1029:5: lv_varCallExpr_0_0= ruleVarCallExpr
            {

            					newCompositeNode(grammarAccess.getVarAssignAccess().getVarCallExprVarCallExprParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_17);
            lv_varCallExpr_0_0=ruleVarCallExpr();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getVarAssignRule());
            					}
            					set(
            						current,
            						"varCallExpr",
            						lv_varCallExpr_0_0,
            						"fr.istic.roboml.RoboML.VarCallExpr");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,22,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getVarAssignAccess().getEqualsSignKeyword_1());
            		
            // InternalRoboML.g:1050:3: ( (lv_expression_2_0= ruleExpression ) )
            // InternalRoboML.g:1051:4: (lv_expression_2_0= ruleExpression )
            {
            // InternalRoboML.g:1051:4: (lv_expression_2_0= ruleExpression )
            // InternalRoboML.g:1052:5: lv_expression_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getVarAssignAccess().getExpressionExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_expression_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getVarAssignRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_2_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVarAssign"


    // $ANTLR start "entryRuleIf"
    // InternalRoboML.g:1073:1: entryRuleIf returns [EObject current=null] : iv_ruleIf= ruleIf EOF ;
    public final EObject entryRuleIf() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIf = null;


        try {
            // InternalRoboML.g:1073:43: (iv_ruleIf= ruleIf EOF )
            // InternalRoboML.g:1074:2: iv_ruleIf= ruleIf EOF
            {
             newCompositeNode(grammarAccess.getIfRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIf=ruleIf();

            state._fsp--;

             current =iv_ruleIf; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIf"


    // $ANTLR start "ruleIf"
    // InternalRoboML.g:1080:1: ruleIf returns [EObject current=null] : (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) ) ( (lv_thenBody_4_0= ruleStatement ) )* otherlv_5= '}' (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )? ) ;
    public final EObject ruleIf() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_10=null;
        EObject lv_expression_1_0 = null;

        EObject lv_thenBody_3_0 = null;

        EObject lv_thenBody_4_0 = null;

        EObject lv_elseBody_8_0 = null;

        EObject lv_elseBody_9_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1086:2: ( (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) ) ( (lv_thenBody_4_0= ruleStatement ) )* otherlv_5= '}' (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )? ) )
            // InternalRoboML.g:1087:2: (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) ) ( (lv_thenBody_4_0= ruleStatement ) )* otherlv_5= '}' (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )? )
            {
            // InternalRoboML.g:1087:2: (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) ) ( (lv_thenBody_4_0= ruleStatement ) )* otherlv_5= '}' (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )? )
            // InternalRoboML.g:1088:3: otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) ) ( (lv_thenBody_4_0= ruleStatement ) )* otherlv_5= '}' (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )?
            {
            otherlv_0=(Token)match(input,23,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getIfAccess().getIfKeyword_0());
            		
            // InternalRoboML.g:1092:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1093:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1093:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1094:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getIfAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_10);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIfRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getIfAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalRoboML.g:1115:3: ( (lv_thenBody_3_0= ruleStatement ) )
            // InternalRoboML.g:1116:4: (lv_thenBody_3_0= ruleStatement )
            {
            // InternalRoboML.g:1116:4: (lv_thenBody_3_0= ruleStatement )
            // InternalRoboML.g:1117:5: lv_thenBody_3_0= ruleStatement
            {

            					newCompositeNode(grammarAccess.getIfAccess().getThenBodyStatementParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_11);
            lv_thenBody_3_0=ruleStatement();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIfRule());
            					}
            					add(
            						current,
            						"thenBody",
            						lv_thenBody_3_0,
            						"fr.istic.roboml.RoboML.Statement");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRoboML.g:1134:3: ( (lv_thenBody_4_0= ruleStatement ) )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( ((LA17_0>=RULE_STRING && LA17_0<=RULE_ID)||(LA17_0>=20 && LA17_0<=21)||LA17_0==23||(LA17_0>=25 && LA17_0<=26)||(LA17_0>=28 && LA17_0<=33)) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalRoboML.g:1135:4: (lv_thenBody_4_0= ruleStatement )
            	    {
            	    // InternalRoboML.g:1135:4: (lv_thenBody_4_0= ruleStatement )
            	    // InternalRoboML.g:1136:5: lv_thenBody_4_0= ruleStatement
            	    {

            	    					newCompositeNode(grammarAccess.getIfAccess().getThenBodyStatementParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_11);
            	    lv_thenBody_4_0=ruleStatement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getIfRule());
            	    					}
            	    					add(
            	    						current,
            	    						"thenBody",
            	    						lv_thenBody_4_0,
            	    						"fr.istic.roboml.RoboML.Statement");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

            otherlv_5=(Token)match(input,16,FOLLOW_19); 

            			newLeafNode(otherlv_5, grammarAccess.getIfAccess().getRightCurlyBracketKeyword_5());
            		
            // InternalRoboML.g:1157:3: (otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}' )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==24) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalRoboML.g:1158:4: otherlv_6= 'Else' otherlv_7= '{' ( (lv_elseBody_8_0= ruleStatement ) ) ( (lv_elseBody_9_0= ruleStatement ) )* otherlv_10= '}'
                    {
                    otherlv_6=(Token)match(input,24,FOLLOW_10); 

                    				newLeafNode(otherlv_6, grammarAccess.getIfAccess().getElseKeyword_6_0());
                    			
                    otherlv_7=(Token)match(input,15,FOLLOW_18); 

                    				newLeafNode(otherlv_7, grammarAccess.getIfAccess().getLeftCurlyBracketKeyword_6_1());
                    			
                    // InternalRoboML.g:1166:4: ( (lv_elseBody_8_0= ruleStatement ) )
                    // InternalRoboML.g:1167:5: (lv_elseBody_8_0= ruleStatement )
                    {
                    // InternalRoboML.g:1167:5: (lv_elseBody_8_0= ruleStatement )
                    // InternalRoboML.g:1168:6: lv_elseBody_8_0= ruleStatement
                    {

                    						newCompositeNode(grammarAccess.getIfAccess().getElseBodyStatementParserRuleCall_6_2_0());
                    					
                    pushFollow(FOLLOW_11);
                    lv_elseBody_8_0=ruleStatement();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getIfRule());
                    						}
                    						add(
                    							current,
                    							"elseBody",
                    							lv_elseBody_8_0,
                    							"fr.istic.roboml.RoboML.Statement");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:1185:4: ( (lv_elseBody_9_0= ruleStatement ) )*
                    loop18:
                    do {
                        int alt18=2;
                        int LA18_0 = input.LA(1);

                        if ( ((LA18_0>=RULE_STRING && LA18_0<=RULE_ID)||(LA18_0>=20 && LA18_0<=21)||LA18_0==23||(LA18_0>=25 && LA18_0<=26)||(LA18_0>=28 && LA18_0<=33)) ) {
                            alt18=1;
                        }


                        switch (alt18) {
                    	case 1 :
                    	    // InternalRoboML.g:1186:5: (lv_elseBody_9_0= ruleStatement )
                    	    {
                    	    // InternalRoboML.g:1186:5: (lv_elseBody_9_0= ruleStatement )
                    	    // InternalRoboML.g:1187:6: lv_elseBody_9_0= ruleStatement
                    	    {

                    	    						newCompositeNode(grammarAccess.getIfAccess().getElseBodyStatementParserRuleCall_6_3_0());
                    	    					
                    	    pushFollow(FOLLOW_11);
                    	    lv_elseBody_9_0=ruleStatement();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getIfRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"elseBody",
                    	    							lv_elseBody_9_0,
                    	    							"fr.istic.roboml.RoboML.Statement");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop18;
                        }
                    } while (true);

                    otherlv_10=(Token)match(input,16,FOLLOW_2); 

                    				newLeafNode(otherlv_10, grammarAccess.getIfAccess().getRightCurlyBracketKeyword_6_4());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIf"


    // $ANTLR start "entryRuleLoop"
    // InternalRoboML.g:1213:1: entryRuleLoop returns [EObject current=null] : iv_ruleLoop= ruleLoop EOF ;
    public final EObject entryRuleLoop() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLoop = null;


        try {
            // InternalRoboML.g:1213:45: (iv_ruleLoop= ruleLoop EOF )
            // InternalRoboML.g:1214:2: iv_ruleLoop= ruleLoop EOF
            {
             newCompositeNode(grammarAccess.getLoopRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLoop=ruleLoop();

            state._fsp--;

             current =iv_ruleLoop; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLoop"


    // $ANTLR start "ruleLoop"
    // InternalRoboML.g:1220:1: ruleLoop returns [EObject current=null] : (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )? otherlv_5= '}' ) ;
    public final EObject ruleLoop() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject lv_expression_1_0 = null;

        EObject lv_body_3_0 = null;

        EObject lv_body_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1226:2: ( (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )? otherlv_5= '}' ) )
            // InternalRoboML.g:1227:2: (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )? otherlv_5= '}' )
            {
            // InternalRoboML.g:1227:2: (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )? otherlv_5= '}' )
            // InternalRoboML.g:1228:3: otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )? otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,25,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getLoopAccess().getLoopKeyword_0());
            		
            // InternalRoboML.g:1232:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1233:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1233:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1234:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getLoopAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_10);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLoopRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getLoopAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalRoboML.g:1255:3: ( ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )* )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( ((LA21_0>=RULE_STRING && LA21_0<=RULE_ID)||(LA21_0>=20 && LA21_0<=21)||LA21_0==23||(LA21_0>=25 && LA21_0<=26)||(LA21_0>=28 && LA21_0<=33)) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalRoboML.g:1256:4: ( (lv_body_3_0= ruleStatement ) ) ( (lv_body_4_0= ruleStatement ) )*
                    {
                    // InternalRoboML.g:1256:4: ( (lv_body_3_0= ruleStatement ) )
                    // InternalRoboML.g:1257:5: (lv_body_3_0= ruleStatement )
                    {
                    // InternalRoboML.g:1257:5: (lv_body_3_0= ruleStatement )
                    // InternalRoboML.g:1258:6: lv_body_3_0= ruleStatement
                    {

                    						newCompositeNode(grammarAccess.getLoopAccess().getBodyStatementParserRuleCall_3_0_0());
                    					
                    pushFollow(FOLLOW_11);
                    lv_body_3_0=ruleStatement();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getLoopRule());
                    						}
                    						add(
                    							current,
                    							"body",
                    							lv_body_3_0,
                    							"fr.istic.roboml.RoboML.Statement");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:1275:4: ( (lv_body_4_0= ruleStatement ) )*
                    loop20:
                    do {
                        int alt20=2;
                        int LA20_0 = input.LA(1);

                        if ( ((LA20_0>=RULE_STRING && LA20_0<=RULE_ID)||(LA20_0>=20 && LA20_0<=21)||LA20_0==23||(LA20_0>=25 && LA20_0<=26)||(LA20_0>=28 && LA20_0<=33)) ) {
                            alt20=1;
                        }


                        switch (alt20) {
                    	case 1 :
                    	    // InternalRoboML.g:1276:5: (lv_body_4_0= ruleStatement )
                    	    {
                    	    // InternalRoboML.g:1276:5: (lv_body_4_0= ruleStatement )
                    	    // InternalRoboML.g:1277:6: lv_body_4_0= ruleStatement
                    	    {

                    	    						newCompositeNode(grammarAccess.getLoopAccess().getBodyStatementParserRuleCall_3_1_0());
                    	    					
                    	    pushFollow(FOLLOW_11);
                    	    lv_body_4_0=ruleStatement();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getLoopRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"body",
                    	    							lv_body_4_0,
                    	    							"fr.istic.roboml.RoboML.Statement");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop20;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_5=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getLoopAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLoop"


    // $ANTLR start "entryRuleSpeedSetter"
    // InternalRoboML.g:1303:1: entryRuleSpeedSetter returns [EObject current=null] : iv_ruleSpeedSetter= ruleSpeedSetter EOF ;
    public final EObject entryRuleSpeedSetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSpeedSetter = null;


        try {
            // InternalRoboML.g:1303:52: (iv_ruleSpeedSetter= ruleSpeedSetter EOF )
            // InternalRoboML.g:1304:2: iv_ruleSpeedSetter= ruleSpeedSetter EOF
            {
             newCompositeNode(grammarAccess.getSpeedSetterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSpeedSetter=ruleSpeedSetter();

            state._fsp--;

             current =iv_ruleSpeedSetter; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSpeedSetter"


    // $ANTLR start "ruleSpeedSetter"
    // InternalRoboML.g:1310:1: ruleSpeedSetter returns [EObject current=null] : (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' ) ;
    public final EObject ruleSpeedSetter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_expression_2_0 = null;

        EObject lv_distanceUnit_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1316:2: ( (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' ) )
            // InternalRoboML.g:1317:2: (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' )
            {
            // InternalRoboML.g:1317:2: (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' )
            // InternalRoboML.g:1318:3: otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getSpeedSetterAccess().getSetSpeedKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getSpeedSetterAccess().getLeftParenthesisKeyword_1());
            		
            // InternalRoboML.g:1326:3: ( (lv_expression_2_0= ruleExpression ) )
            // InternalRoboML.g:1327:4: (lv_expression_2_0= ruleExpression )
            {
            // InternalRoboML.g:1327:4: (lv_expression_2_0= ruleExpression )
            // InternalRoboML.g:1328:5: lv_expression_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getSpeedSetterAccess().getExpressionExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_20);
            lv_expression_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSpeedSetterRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_2_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_3, grammarAccess.getSpeedSetterAccess().getInKeyword_3());
            		
            // InternalRoboML.g:1349:3: ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1350:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1350:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            // InternalRoboML.g:1351:5: lv_distanceUnit_4_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getSpeedSetterAccess().getDistanceUnitDistanceUnitParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_14);
            lv_distanceUnit_4_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSpeedSetterRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_4_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getSpeedSetterAccess().getRightParenthesisKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSpeedSetter"


    // $ANTLR start "entryRuleUnclock"
    // InternalRoboML.g:1376:1: entryRuleUnclock returns [EObject current=null] : iv_ruleUnclock= ruleUnclock EOF ;
    public final EObject entryRuleUnclock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUnclock = null;


        try {
            // InternalRoboML.g:1376:48: (iv_ruleUnclock= ruleUnclock EOF )
            // InternalRoboML.g:1377:2: iv_ruleUnclock= ruleUnclock EOF
            {
             newCompositeNode(grammarAccess.getUnclockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUnclock=ruleUnclock();

            state._fsp--;

             current =iv_ruleUnclock; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUnclock"


    // $ANTLR start "ruleUnclock"
    // InternalRoboML.g:1383:1: ruleUnclock returns [EObject current=null] : (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleUnclock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1389:2: ( (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalRoboML.g:1390:2: (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:1390:2: (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalRoboML.g:1391:3: otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,28,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getUnclockAccess().getUnclockKeyword_0());
            		
            // InternalRoboML.g:1395:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1396:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1396:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1397:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getUnclockAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getUnclockRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUnclock"


    // $ANTLR start "entryRuleClock"
    // InternalRoboML.g:1418:1: entryRuleClock returns [EObject current=null] : iv_ruleClock= ruleClock EOF ;
    public final EObject entryRuleClock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClock = null;


        try {
            // InternalRoboML.g:1418:46: (iv_ruleClock= ruleClock EOF )
            // InternalRoboML.g:1419:2: iv_ruleClock= ruleClock EOF
            {
             newCompositeNode(grammarAccess.getClockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClock=ruleClock();

            state._fsp--;

             current =iv_ruleClock; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClock"


    // $ANTLR start "ruleClock"
    // InternalRoboML.g:1425:1: ruleClock returns [EObject current=null] : (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleClock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1431:2: ( (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalRoboML.g:1432:2: (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:1432:2: (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalRoboML.g:1433:3: otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getClockAccess().getClockKeyword_0());
            		
            // InternalRoboML.g:1437:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1438:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1438:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1439:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getClockAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClockRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClock"


    // $ANTLR start "entryRuleRight"
    // InternalRoboML.g:1460:1: entryRuleRight returns [EObject current=null] : iv_ruleRight= ruleRight EOF ;
    public final EObject entryRuleRight() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRight = null;


        try {
            // InternalRoboML.g:1460:46: (iv_ruleRight= ruleRight EOF )
            // InternalRoboML.g:1461:2: iv_ruleRight= ruleRight EOF
            {
             newCompositeNode(grammarAccess.getRightRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRight=ruleRight();

            state._fsp--;

             current =iv_ruleRight; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRight"


    // $ANTLR start "ruleRight"
    // InternalRoboML.g:1467:1: ruleRight returns [EObject current=null] : (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleRight() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1473:2: ( (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1474:2: (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1474:2: (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1475:3: otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,30,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getRightAccess().getRightKeyword_0());
            		
            // InternalRoboML.g:1479:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1480:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1480:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1481:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getRightAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRightRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getRightAccess().getInKeyword_2());
            		
            // InternalRoboML.g:1502:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1503:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1503:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1504:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getRightAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRightRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_3_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRight"


    // $ANTLR start "entryRuleLeft"
    // InternalRoboML.g:1525:1: entryRuleLeft returns [EObject current=null] : iv_ruleLeft= ruleLeft EOF ;
    public final EObject entryRuleLeft() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLeft = null;


        try {
            // InternalRoboML.g:1525:45: (iv_ruleLeft= ruleLeft EOF )
            // InternalRoboML.g:1526:2: iv_ruleLeft= ruleLeft EOF
            {
             newCompositeNode(grammarAccess.getLeftRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLeft=ruleLeft();

            state._fsp--;

             current =iv_ruleLeft; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLeft"


    // $ANTLR start "ruleLeft"
    // InternalRoboML.g:1532:1: ruleLeft returns [EObject current=null] : (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleLeft() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1538:2: ( (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1539:2: (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1539:2: (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1540:3: otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,31,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getLeftAccess().getLeftKeyword_0());
            		
            // InternalRoboML.g:1544:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1545:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1545:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1546:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getLeftAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLeftRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getLeftAccess().getInKeyword_2());
            		
            // InternalRoboML.g:1567:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1568:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1568:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1569:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getLeftAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLeftRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_3_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLeft"


    // $ANTLR start "entryRuleForward"
    // InternalRoboML.g:1590:1: entryRuleForward returns [EObject current=null] : iv_ruleForward= ruleForward EOF ;
    public final EObject entryRuleForward() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleForward = null;


        try {
            // InternalRoboML.g:1590:48: (iv_ruleForward= ruleForward EOF )
            // InternalRoboML.g:1591:2: iv_ruleForward= ruleForward EOF
            {
             newCompositeNode(grammarAccess.getForwardRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleForward=ruleForward();

            state._fsp--;

             current =iv_ruleForward; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleForward"


    // $ANTLR start "ruleForward"
    // InternalRoboML.g:1597:1: ruleForward returns [EObject current=null] : (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleForward() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1603:2: ( (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1604:2: (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1604:2: (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1605:3: otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,32,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getForwardAccess().getForwardKeyword_0());
            		
            // InternalRoboML.g:1609:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1610:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1610:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1611:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getForwardAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getForwardRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getForwardAccess().getInKeyword_2());
            		
            // InternalRoboML.g:1632:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1633:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1633:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1634:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getForwardAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getForwardRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_3_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleForward"


    // $ANTLR start "entryRuleBackward"
    // InternalRoboML.g:1655:1: entryRuleBackward returns [EObject current=null] : iv_ruleBackward= ruleBackward EOF ;
    public final EObject entryRuleBackward() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBackward = null;


        try {
            // InternalRoboML.g:1655:49: (iv_ruleBackward= ruleBackward EOF )
            // InternalRoboML.g:1656:2: iv_ruleBackward= ruleBackward EOF
            {
             newCompositeNode(grammarAccess.getBackwardRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBackward=ruleBackward();

            state._fsp--;

             current =iv_ruleBackward; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBackward"


    // $ANTLR start "ruleBackward"
    // InternalRoboML.g:1662:1: ruleBackward returns [EObject current=null] : (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleBackward() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1668:2: ( (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1669:2: (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1669:2: (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1670:3: otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,33,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getBackwardAccess().getBackwardKeyword_0());
            		
            // InternalRoboML.g:1674:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1675:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1675:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1676:5: lv_expression_1_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getBackwardAccess().getExpressionExpressionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBackwardRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_1_0,
            						"fr.istic.roboml.RoboML.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getBackwardAccess().getInKeyword_2());
            		
            // InternalRoboML.g:1697:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1698:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1698:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1699:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getBackwardAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBackwardRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_3_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBackward"


    // $ANTLR start "entryRuleCallStmt"
    // InternalRoboML.g:1720:1: entryRuleCallStmt returns [EObject current=null] : iv_ruleCallStmt= ruleCallStmt EOF ;
    public final EObject entryRuleCallStmt() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCallStmt = null;


        try {
            // InternalRoboML.g:1720:49: (iv_ruleCallStmt= ruleCallStmt EOF )
            // InternalRoboML.g:1721:2: iv_ruleCallStmt= ruleCallStmt EOF
            {
             newCompositeNode(grammarAccess.getCallStmtRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCallStmt=ruleCallStmt();

            state._fsp--;

             current =iv_ruleCallStmt; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCallStmt"


    // $ANTLR start "ruleCallStmt"
    // InternalRoboML.g:1727:1: ruleCallStmt returns [EObject current=null] : ( (lv_funcCall_0_0= ruleFuncCall ) ) ;
    public final EObject ruleCallStmt() throws RecognitionException {
        EObject current = null;

        EObject lv_funcCall_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1733:2: ( ( (lv_funcCall_0_0= ruleFuncCall ) ) )
            // InternalRoboML.g:1734:2: ( (lv_funcCall_0_0= ruleFuncCall ) )
            {
            // InternalRoboML.g:1734:2: ( (lv_funcCall_0_0= ruleFuncCall ) )
            // InternalRoboML.g:1735:3: (lv_funcCall_0_0= ruleFuncCall )
            {
            // InternalRoboML.g:1735:3: (lv_funcCall_0_0= ruleFuncCall )
            // InternalRoboML.g:1736:4: lv_funcCall_0_0= ruleFuncCall
            {

            				newCompositeNode(grammarAccess.getCallStmtAccess().getFuncCallFuncCallParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_funcCall_0_0=ruleFuncCall();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getCallStmtRule());
            				}
            				set(
            					current,
            					"funcCall",
            					lv_funcCall_0_0,
            					"fr.istic.roboml.RoboML.FuncCall");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCallStmt"


    // $ANTLR start "entryRuleFuncCall"
    // InternalRoboML.g:1756:1: entryRuleFuncCall returns [EObject current=null] : iv_ruleFuncCall= ruleFuncCall EOF ;
    public final EObject entryRuleFuncCall() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFuncCall = null;


        try {
            // InternalRoboML.g:1756:49: (iv_ruleFuncCall= ruleFuncCall EOF )
            // InternalRoboML.g:1757:2: iv_ruleFuncCall= ruleFuncCall EOF
            {
             newCompositeNode(grammarAccess.getFuncCallRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFuncCall=ruleFuncCall();

            state._fsp--;

             current =iv_ruleFuncCall; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFuncCall"


    // $ANTLR start "ruleFuncCall"
    // InternalRoboML.g:1763:1: ruleFuncCall returns [EObject current=null] : ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) ;
    public final EObject ruleFuncCall() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_params_2_0 = null;

        EObject lv_params_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1769:2: ( ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) )
            // InternalRoboML.g:1770:2: ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            {
            // InternalRoboML.g:1770:2: ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            // InternalRoboML.g:1771:3: ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')'
            {
            // InternalRoboML.g:1771:3: ( ( ruleEString ) )
            // InternalRoboML.g:1772:4: ( ruleEString )
            {
            // InternalRoboML.g:1772:4: ( ruleEString )
            // InternalRoboML.g:1773:5: ruleEString
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getFuncCallRule());
            					}
            				

            					newCompositeNode(grammarAccess.getFuncCallAccess().getFunctionFunctionCrossReference_0_0());
            				
            pushFollow(FOLLOW_7);
            ruleEString();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,12,FOLLOW_22); 

            			newLeafNode(otherlv_1, grammarAccess.getFuncCallAccess().getLeftParenthesisKeyword_1());
            		
            // InternalRoboML.g:1791:3: ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( ((LA23_0>=RULE_STRING && LA23_0<=RULE_INT)||LA23_0==12||LA23_0==41||(LA23_0>=44 && LA23_0<=47)) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalRoboML.g:1792:4: ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    {
                    // InternalRoboML.g:1792:4: ( (lv_params_2_0= ruleExpression ) )
                    // InternalRoboML.g:1793:5: (lv_params_2_0= ruleExpression )
                    {
                    // InternalRoboML.g:1793:5: (lv_params_2_0= ruleExpression )
                    // InternalRoboML.g:1794:6: lv_params_2_0= ruleExpression
                    {

                    						newCompositeNode(grammarAccess.getFuncCallAccess().getParamsExpressionParserRuleCall_2_0_0());
                    					
                    pushFollow(FOLLOW_9);
                    lv_params_2_0=ruleExpression();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getFuncCallRule());
                    						}
                    						add(
                    							current,
                    							"params",
                    							lv_params_2_0,
                    							"fr.istic.roboml.RoboML.Expression");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalRoboML.g:1811:4: (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    loop22:
                    do {
                        int alt22=2;
                        int LA22_0 = input.LA(1);

                        if ( (LA22_0==13) ) {
                            alt22=1;
                        }


                        switch (alt22) {
                    	case 1 :
                    	    // InternalRoboML.g:1812:5: otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) )
                    	    {
                    	    otherlv_3=(Token)match(input,13,FOLLOW_15); 

                    	    					newLeafNode(otherlv_3, grammarAccess.getFuncCallAccess().getCommaKeyword_2_1_0());
                    	    				
                    	    // InternalRoboML.g:1816:5: ( (lv_params_4_0= ruleExpression ) )
                    	    // InternalRoboML.g:1817:6: (lv_params_4_0= ruleExpression )
                    	    {
                    	    // InternalRoboML.g:1817:6: (lv_params_4_0= ruleExpression )
                    	    // InternalRoboML.g:1818:7: lv_params_4_0= ruleExpression
                    	    {

                    	    							newCompositeNode(grammarAccess.getFuncCallAccess().getParamsExpressionParserRuleCall_2_1_1_0());
                    	    						
                    	    pushFollow(FOLLOW_9);
                    	    lv_params_4_0=ruleExpression();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getFuncCallRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"params",
                    	    								lv_params_4_0,
                    	    								"fr.istic.roboml.RoboML.Expression");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop22;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getFuncCallAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFuncCall"


    // $ANTLR start "entryRuleVarCallExpr"
    // InternalRoboML.g:1845:1: entryRuleVarCallExpr returns [EObject current=null] : iv_ruleVarCallExpr= ruleVarCallExpr EOF ;
    public final EObject entryRuleVarCallExpr() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarCallExpr = null;


        try {
            // InternalRoboML.g:1845:52: (iv_ruleVarCallExpr= ruleVarCallExpr EOF )
            // InternalRoboML.g:1846:2: iv_ruleVarCallExpr= ruleVarCallExpr EOF
            {
             newCompositeNode(grammarAccess.getVarCallExprRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVarCallExpr=ruleVarCallExpr();

            state._fsp--;

             current =iv_ruleVarCallExpr; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleVarCallExpr"


    // $ANTLR start "ruleVarCallExpr"
    // InternalRoboML.g:1852:1: ruleVarCallExpr returns [EObject current=null] : ( ( ruleEString ) ) ;
    public final EObject ruleVarCallExpr() throws RecognitionException {
        EObject current = null;


        	enterRule();

        try {
            // InternalRoboML.g:1858:2: ( ( ( ruleEString ) ) )
            // InternalRoboML.g:1859:2: ( ( ruleEString ) )
            {
            // InternalRoboML.g:1859:2: ( ( ruleEString ) )
            // InternalRoboML.g:1860:3: ( ruleEString )
            {
            // InternalRoboML.g:1860:3: ( ruleEString )
            // InternalRoboML.g:1861:4: ruleEString
            {

            				if (current==null) {
            					current = createModelElement(grammarAccess.getVarCallExprRule());
            				}
            			

            				newCompositeNode(grammarAccess.getVarCallExprAccess().getVarDeclVarDeclCrossReference_0());
            			
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;


            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVarCallExpr"


    // $ANTLR start "entryRuleOrExpression"
    // InternalRoboML.g:1878:1: entryRuleOrExpression returns [EObject current=null] : iv_ruleOrExpression= ruleOrExpression EOF ;
    public final EObject entryRuleOrExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOrExpression = null;


        try {
            // InternalRoboML.g:1878:53: (iv_ruleOrExpression= ruleOrExpression EOF )
            // InternalRoboML.g:1879:2: iv_ruleOrExpression= ruleOrExpression EOF
            {
             newCompositeNode(grammarAccess.getOrExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOrExpression=ruleOrExpression();

            state._fsp--;

             current =iv_ruleOrExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOrExpression"


    // $ANTLR start "ruleOrExpression"
    // InternalRoboML.g:1885:1: ruleOrExpression returns [EObject current=null] : (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* ) ;
    public final EObject ruleOrExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_AndExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1891:2: ( (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* ) )
            // InternalRoboML.g:1892:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* )
            {
            // InternalRoboML.g:1892:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* )
            // InternalRoboML.g:1893:3: this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )*
            {

            			newCompositeNode(grammarAccess.getOrExpressionAccess().getAndExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_23);
            this_AndExpression_0=ruleAndExpression();

            state._fsp--;


            			current = this_AndExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:1901:3: ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )*
            loop24:
            do {
                int alt24=2;
                int LA24_0 = input.LA(1);

                if ( (LA24_0==34) ) {
                    alt24=1;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalRoboML.g:1902:4: () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) )
            	    {
            	    // InternalRoboML.g:1902:4: ()
            	    // InternalRoboML.g:1903:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getOrExpressionAccess().getOrOpLeftExprAction_1_0(),
            	    						current);
            	    				

            	    }

            	    otherlv_2=(Token)match(input,34,FOLLOW_15); 

            	    				newLeafNode(otherlv_2, grammarAccess.getOrExpressionAccess().getOrKeyword_1_1());
            	    			
            	    // InternalRoboML.g:1913:4: ( (lv_rightExpr_3_0= ruleAndExpression ) )
            	    // InternalRoboML.g:1914:5: (lv_rightExpr_3_0= ruleAndExpression )
            	    {
            	    // InternalRoboML.g:1914:5: (lv_rightExpr_3_0= ruleAndExpression )
            	    // InternalRoboML.g:1915:6: lv_rightExpr_3_0= ruleAndExpression
            	    {

            	    						newCompositeNode(grammarAccess.getOrExpressionAccess().getRightExprAndExpressionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_23);
            	    lv_rightExpr_3_0=ruleAndExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getOrExpressionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"rightExpr",
            	    							lv_rightExpr_3_0,
            	    							"fr.istic.roboml.RoboML.AndExpression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOrExpression"


    // $ANTLR start "entryRuleAndExpression"
    // InternalRoboML.g:1937:1: entryRuleAndExpression returns [EObject current=null] : iv_ruleAndExpression= ruleAndExpression EOF ;
    public final EObject entryRuleAndExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAndExpression = null;


        try {
            // InternalRoboML.g:1937:54: (iv_ruleAndExpression= ruleAndExpression EOF )
            // InternalRoboML.g:1938:2: iv_ruleAndExpression= ruleAndExpression EOF
            {
             newCompositeNode(grammarAccess.getAndExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAndExpression=ruleAndExpression();

            state._fsp--;

             current =iv_ruleAndExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAndExpression"


    // $ANTLR start "ruleAndExpression"
    // InternalRoboML.g:1944:1: ruleAndExpression returns [EObject current=null] : (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* ) ;
    public final EObject ruleAndExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_EqualityExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1950:2: ( (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* ) )
            // InternalRoboML.g:1951:2: (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* )
            {
            // InternalRoboML.g:1951:2: (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* )
            // InternalRoboML.g:1952:3: this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )*
            {

            			newCompositeNode(grammarAccess.getAndExpressionAccess().getEqualityExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_24);
            this_EqualityExpression_0=ruleEqualityExpression();

            state._fsp--;


            			current = this_EqualityExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:1960:3: ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )*
            loop25:
            do {
                int alt25=2;
                int LA25_0 = input.LA(1);

                if ( (LA25_0==35) ) {
                    alt25=1;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalRoboML.g:1961:4: () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) )
            	    {
            	    // InternalRoboML.g:1961:4: ()
            	    // InternalRoboML.g:1962:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getAndExpressionAccess().getAndOpLeftExprAction_1_0(),
            	    						current);
            	    				

            	    }

            	    otherlv_2=(Token)match(input,35,FOLLOW_15); 

            	    				newLeafNode(otherlv_2, grammarAccess.getAndExpressionAccess().getAndKeyword_1_1());
            	    			
            	    // InternalRoboML.g:1972:4: ( (lv_rightExpr_3_0= ruleEqualityExpression ) )
            	    // InternalRoboML.g:1973:5: (lv_rightExpr_3_0= ruleEqualityExpression )
            	    {
            	    // InternalRoboML.g:1973:5: (lv_rightExpr_3_0= ruleEqualityExpression )
            	    // InternalRoboML.g:1974:6: lv_rightExpr_3_0= ruleEqualityExpression
            	    {

            	    						newCompositeNode(grammarAccess.getAndExpressionAccess().getRightExprEqualityExpressionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_24);
            	    lv_rightExpr_3_0=ruleEqualityExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAndExpressionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"rightExpr",
            	    							lv_rightExpr_3_0,
            	    							"fr.istic.roboml.RoboML.EqualityExpression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAndExpression"


    // $ANTLR start "entryRuleEqualityExpression"
    // InternalRoboML.g:1996:1: entryRuleEqualityExpression returns [EObject current=null] : iv_ruleEqualityExpression= ruleEqualityExpression EOF ;
    public final EObject entryRuleEqualityExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEqualityExpression = null;


        try {
            // InternalRoboML.g:1996:59: (iv_ruleEqualityExpression= ruleEqualityExpression EOF )
            // InternalRoboML.g:1997:2: iv_ruleEqualityExpression= ruleEqualityExpression EOF
            {
             newCompositeNode(grammarAccess.getEqualityExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEqualityExpression=ruleEqualityExpression();

            state._fsp--;

             current =iv_ruleEqualityExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEqualityExpression"


    // $ANTLR start "ruleEqualityExpression"
    // InternalRoboML.g:2003:1: ruleEqualityExpression returns [EObject current=null] : (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* ) ;
    public final EObject ruleEqualityExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_ComparisonExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2009:2: ( (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* ) )
            // InternalRoboML.g:2010:2: (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* )
            {
            // InternalRoboML.g:2010:2: (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* )
            // InternalRoboML.g:2011:3: this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )*
            {

            			newCompositeNode(grammarAccess.getEqualityExpressionAccess().getComparisonExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_25);
            this_ComparisonExpression_0=ruleComparisonExpression();

            state._fsp--;


            			current = this_ComparisonExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:2019:3: ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )*
            loop26:
            do {
                int alt26=3;
                int LA26_0 = input.LA(1);

                if ( (LA26_0==36) ) {
                    alt26=1;
                }
                else if ( (LA26_0==37) ) {
                    alt26=2;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalRoboML.g:2020:4: ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) )
            	    {
            	    // InternalRoboML.g:2020:4: ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) )
            	    // InternalRoboML.g:2021:5: () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) )
            	    {
            	    // InternalRoboML.g:2021:5: ()
            	    // InternalRoboML.g:2022:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getEqualityExpressionAccess().getEqualOpLeftExprAction_1_0_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_2=(Token)match(input,36,FOLLOW_15); 

            	    					newLeafNode(otherlv_2, grammarAccess.getEqualityExpressionAccess().getEqualsSignEqualsSignKeyword_1_0_1());
            	    				
            	    // InternalRoboML.g:2032:5: ( (lv_rightExpr_3_0= ruleComparisonExpression ) )
            	    // InternalRoboML.g:2033:6: (lv_rightExpr_3_0= ruleComparisonExpression )
            	    {
            	    // InternalRoboML.g:2033:6: (lv_rightExpr_3_0= ruleComparisonExpression )
            	    // InternalRoboML.g:2034:7: lv_rightExpr_3_0= ruleComparisonExpression
            	    {

            	    							newCompositeNode(grammarAccess.getEqualityExpressionAccess().getRightExprComparisonExpressionParserRuleCall_1_0_2_0());
            	    						
            	    pushFollow(FOLLOW_25);
            	    lv_rightExpr_3_0=ruleComparisonExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getEqualityExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_3_0,
            	    								"fr.istic.roboml.RoboML.ComparisonExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2053:4: ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) )
            	    {
            	    // InternalRoboML.g:2053:4: ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) )
            	    // InternalRoboML.g:2054:5: () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) )
            	    {
            	    // InternalRoboML.g:2054:5: ()
            	    // InternalRoboML.g:2055:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getEqualityExpressionAccess().getDiffOpLeftExprAction_1_1_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_5=(Token)match(input,37,FOLLOW_15); 

            	    					newLeafNode(otherlv_5, grammarAccess.getEqualityExpressionAccess().getExclamationMarkEqualsSignKeyword_1_1_1());
            	    				
            	    // InternalRoboML.g:2065:5: ( (lv_rightExpr_6_0= ruleComparisonExpression ) )
            	    // InternalRoboML.g:2066:6: (lv_rightExpr_6_0= ruleComparisonExpression )
            	    {
            	    // InternalRoboML.g:2066:6: (lv_rightExpr_6_0= ruleComparisonExpression )
            	    // InternalRoboML.g:2067:7: lv_rightExpr_6_0= ruleComparisonExpression
            	    {

            	    							newCompositeNode(grammarAccess.getEqualityExpressionAccess().getRightExprComparisonExpressionParserRuleCall_1_1_2_0());
            	    						
            	    pushFollow(FOLLOW_25);
            	    lv_rightExpr_6_0=ruleComparisonExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getEqualityExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_6_0,
            	    								"fr.istic.roboml.RoboML.ComparisonExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEqualityExpression"


    // $ANTLR start "entryRuleComparisonExpression"
    // InternalRoboML.g:2090:1: entryRuleComparisonExpression returns [EObject current=null] : iv_ruleComparisonExpression= ruleComparisonExpression EOF ;
    public final EObject entryRuleComparisonExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparisonExpression = null;


        try {
            // InternalRoboML.g:2090:61: (iv_ruleComparisonExpression= ruleComparisonExpression EOF )
            // InternalRoboML.g:2091:2: iv_ruleComparisonExpression= ruleComparisonExpression EOF
            {
             newCompositeNode(grammarAccess.getComparisonExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComparisonExpression=ruleComparisonExpression();

            state._fsp--;

             current =iv_ruleComparisonExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComparisonExpression"


    // $ANTLR start "ruleComparisonExpression"
    // InternalRoboML.g:2097:1: ruleComparisonExpression returns [EObject current=null] : (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* ) ;
    public final EObject ruleComparisonExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_AdditiveExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2103:2: ( (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* ) )
            // InternalRoboML.g:2104:2: (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* )
            {
            // InternalRoboML.g:2104:2: (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* )
            // InternalRoboML.g:2105:3: this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )*
            {

            			newCompositeNode(grammarAccess.getComparisonExpressionAccess().getAdditiveExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_26);
            this_AdditiveExpression_0=ruleAdditiveExpression();

            state._fsp--;


            			current = this_AdditiveExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:2113:3: ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )*
            loop27:
            do {
                int alt27=3;
                int LA27_0 = input.LA(1);

                if ( (LA27_0==38) ) {
                    alt27=1;
                }
                else if ( (LA27_0==39) ) {
                    alt27=2;
                }


                switch (alt27) {
            	case 1 :
            	    // InternalRoboML.g:2114:4: ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) )
            	    {
            	    // InternalRoboML.g:2114:4: ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) )
            	    // InternalRoboML.g:2115:5: () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) )
            	    {
            	    // InternalRoboML.g:2115:5: ()
            	    // InternalRoboML.g:2116:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getComparisonExpressionAccess().getSupOpLeftExprAction_1_0_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_2=(Token)match(input,38,FOLLOW_15); 

            	    					newLeafNode(otherlv_2, grammarAccess.getComparisonExpressionAccess().getGreaterThanSignKeyword_1_0_1());
            	    				
            	    // InternalRoboML.g:2126:5: ( (lv_rightExpr_3_0= ruleAdditiveExpression ) )
            	    // InternalRoboML.g:2127:6: (lv_rightExpr_3_0= ruleAdditiveExpression )
            	    {
            	    // InternalRoboML.g:2127:6: (lv_rightExpr_3_0= ruleAdditiveExpression )
            	    // InternalRoboML.g:2128:7: lv_rightExpr_3_0= ruleAdditiveExpression
            	    {

            	    							newCompositeNode(grammarAccess.getComparisonExpressionAccess().getRightExprAdditiveExpressionParserRuleCall_1_0_2_0());
            	    						
            	    pushFollow(FOLLOW_26);
            	    lv_rightExpr_3_0=ruleAdditiveExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getComparisonExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_3_0,
            	    								"fr.istic.roboml.RoboML.AdditiveExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2147:4: ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) )
            	    {
            	    // InternalRoboML.g:2147:4: ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) )
            	    // InternalRoboML.g:2148:5: () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) )
            	    {
            	    // InternalRoboML.g:2148:5: ()
            	    // InternalRoboML.g:2149:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getComparisonExpressionAccess().getInfOpLeftExprAction_1_1_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_5=(Token)match(input,39,FOLLOW_15); 

            	    					newLeafNode(otherlv_5, grammarAccess.getComparisonExpressionAccess().getLessThanSignKeyword_1_1_1());
            	    				
            	    // InternalRoboML.g:2159:5: ( (lv_rightExpr_6_0= ruleAdditiveExpression ) )
            	    // InternalRoboML.g:2160:6: (lv_rightExpr_6_0= ruleAdditiveExpression )
            	    {
            	    // InternalRoboML.g:2160:6: (lv_rightExpr_6_0= ruleAdditiveExpression )
            	    // InternalRoboML.g:2161:7: lv_rightExpr_6_0= ruleAdditiveExpression
            	    {

            	    							newCompositeNode(grammarAccess.getComparisonExpressionAccess().getRightExprAdditiveExpressionParserRuleCall_1_1_2_0());
            	    						
            	    pushFollow(FOLLOW_26);
            	    lv_rightExpr_6_0=ruleAdditiveExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getComparisonExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_6_0,
            	    								"fr.istic.roboml.RoboML.AdditiveExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop27;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparisonExpression"


    // $ANTLR start "entryRuleAdditiveExpression"
    // InternalRoboML.g:2184:1: entryRuleAdditiveExpression returns [EObject current=null] : iv_ruleAdditiveExpression= ruleAdditiveExpression EOF ;
    public final EObject entryRuleAdditiveExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAdditiveExpression = null;


        try {
            // InternalRoboML.g:2184:59: (iv_ruleAdditiveExpression= ruleAdditiveExpression EOF )
            // InternalRoboML.g:2185:2: iv_ruleAdditiveExpression= ruleAdditiveExpression EOF
            {
             newCompositeNode(grammarAccess.getAdditiveExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAdditiveExpression=ruleAdditiveExpression();

            state._fsp--;

             current =iv_ruleAdditiveExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAdditiveExpression"


    // $ANTLR start "ruleAdditiveExpression"
    // InternalRoboML.g:2191:1: ruleAdditiveExpression returns [EObject current=null] : (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* ) ;
    public final EObject ruleAdditiveExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_MultiplicativeExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2197:2: ( (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* ) )
            // InternalRoboML.g:2198:2: (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* )
            {
            // InternalRoboML.g:2198:2: (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* )
            // InternalRoboML.g:2199:3: this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )*
            {

            			newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getMultiplicativeExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_27);
            this_MultiplicativeExpression_0=ruleMultiplicativeExpression();

            state._fsp--;


            			current = this_MultiplicativeExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:2207:3: ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )*
            loop28:
            do {
                int alt28=3;
                int LA28_0 = input.LA(1);

                if ( (LA28_0==40) ) {
                    alt28=1;
                }
                else if ( (LA28_0==41) ) {
                    alt28=2;
                }


                switch (alt28) {
            	case 1 :
            	    // InternalRoboML.g:2208:4: ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) )
            	    {
            	    // InternalRoboML.g:2208:4: ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) )
            	    // InternalRoboML.g:2209:5: () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) )
            	    {
            	    // InternalRoboML.g:2209:5: ()
            	    // InternalRoboML.g:2210:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getAdditiveExpressionAccess().getPlusOpLeftExprAction_1_0_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_2=(Token)match(input,40,FOLLOW_15); 

            	    					newLeafNode(otherlv_2, grammarAccess.getAdditiveExpressionAccess().getPlusSignKeyword_1_0_1());
            	    				
            	    // InternalRoboML.g:2220:5: ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) )
            	    // InternalRoboML.g:2221:6: (lv_rightExpr_3_0= ruleMultiplicativeExpression )
            	    {
            	    // InternalRoboML.g:2221:6: (lv_rightExpr_3_0= ruleMultiplicativeExpression )
            	    // InternalRoboML.g:2222:7: lv_rightExpr_3_0= ruleMultiplicativeExpression
            	    {

            	    							newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getRightExprMultiplicativeExpressionParserRuleCall_1_0_2_0());
            	    						
            	    pushFollow(FOLLOW_27);
            	    lv_rightExpr_3_0=ruleMultiplicativeExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getAdditiveExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_3_0,
            	    								"fr.istic.roboml.RoboML.MultiplicativeExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2241:4: ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) )
            	    {
            	    // InternalRoboML.g:2241:4: ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) )
            	    // InternalRoboML.g:2242:5: () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) )
            	    {
            	    // InternalRoboML.g:2242:5: ()
            	    // InternalRoboML.g:2243:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getAdditiveExpressionAccess().getMinusOpLeftExprAction_1_1_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_5=(Token)match(input,41,FOLLOW_15); 

            	    					newLeafNode(otherlv_5, grammarAccess.getAdditiveExpressionAccess().getHyphenMinusKeyword_1_1_1());
            	    				
            	    // InternalRoboML.g:2253:5: ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) )
            	    // InternalRoboML.g:2254:6: (lv_rightExpr_6_0= ruleMultiplicativeExpression )
            	    {
            	    // InternalRoboML.g:2254:6: (lv_rightExpr_6_0= ruleMultiplicativeExpression )
            	    // InternalRoboML.g:2255:7: lv_rightExpr_6_0= ruleMultiplicativeExpression
            	    {

            	    							newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getRightExprMultiplicativeExpressionParserRuleCall_1_1_2_0());
            	    						
            	    pushFollow(FOLLOW_27);
            	    lv_rightExpr_6_0=ruleMultiplicativeExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getAdditiveExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_6_0,
            	    								"fr.istic.roboml.RoboML.MultiplicativeExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop28;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAdditiveExpression"


    // $ANTLR start "entryRuleMultiplicativeExpression"
    // InternalRoboML.g:2278:1: entryRuleMultiplicativeExpression returns [EObject current=null] : iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF ;
    public final EObject entryRuleMultiplicativeExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMultiplicativeExpression = null;


        try {
            // InternalRoboML.g:2278:65: (iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF )
            // InternalRoboML.g:2279:2: iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF
            {
             newCompositeNode(grammarAccess.getMultiplicativeExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMultiplicativeExpression=ruleMultiplicativeExpression();

            state._fsp--;

             current =iv_ruleMultiplicativeExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMultiplicativeExpression"


    // $ANTLR start "ruleMultiplicativeExpression"
    // InternalRoboML.g:2285:1: ruleMultiplicativeExpression returns [EObject current=null] : (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* ) ;
    public final EObject ruleMultiplicativeExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_AtomicExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2291:2: ( (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* ) )
            // InternalRoboML.g:2292:2: (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* )
            {
            // InternalRoboML.g:2292:2: (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* )
            // InternalRoboML.g:2293:3: this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )*
            {

            			newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getAtomicExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_28);
            this_AtomicExpression_0=ruleAtomicExpression();

            state._fsp--;


            			current = this_AtomicExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalRoboML.g:2301:3: ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )*
            loop29:
            do {
                int alt29=3;
                int LA29_0 = input.LA(1);

                if ( (LA29_0==42) ) {
                    alt29=1;
                }
                else if ( (LA29_0==43) ) {
                    alt29=2;
                }


                switch (alt29) {
            	case 1 :
            	    // InternalRoboML.g:2302:4: ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) )
            	    {
            	    // InternalRoboML.g:2302:4: ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) )
            	    // InternalRoboML.g:2303:5: () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) )
            	    {
            	    // InternalRoboML.g:2303:5: ()
            	    // InternalRoboML.g:2304:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getMultiplicativeExpressionAccess().getMultOpLeftExprAction_1_0_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_2=(Token)match(input,42,FOLLOW_15); 

            	    					newLeafNode(otherlv_2, grammarAccess.getMultiplicativeExpressionAccess().getAsteriskKeyword_1_0_1());
            	    				
            	    // InternalRoboML.g:2314:5: ( (lv_rightExpr_3_0= ruleAtomicExpression ) )
            	    // InternalRoboML.g:2315:6: (lv_rightExpr_3_0= ruleAtomicExpression )
            	    {
            	    // InternalRoboML.g:2315:6: (lv_rightExpr_3_0= ruleAtomicExpression )
            	    // InternalRoboML.g:2316:7: lv_rightExpr_3_0= ruleAtomicExpression
            	    {

            	    							newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getRightExprAtomicExpressionParserRuleCall_1_0_2_0());
            	    						
            	    pushFollow(FOLLOW_28);
            	    lv_rightExpr_3_0=ruleAtomicExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getMultiplicativeExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_3_0,
            	    								"fr.istic.roboml.RoboML.AtomicExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2335:4: ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) )
            	    {
            	    // InternalRoboML.g:2335:4: ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) )
            	    // InternalRoboML.g:2336:5: () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) )
            	    {
            	    // InternalRoboML.g:2336:5: ()
            	    // InternalRoboML.g:2337:6: 
            	    {

            	    						current = forceCreateModelElementAndSet(
            	    							grammarAccess.getMultiplicativeExpressionAccess().getDivOpLeftExprAction_1_1_0(),
            	    							current);
            	    					

            	    }

            	    otherlv_5=(Token)match(input,43,FOLLOW_15); 

            	    					newLeafNode(otherlv_5, grammarAccess.getMultiplicativeExpressionAccess().getSolidusKeyword_1_1_1());
            	    				
            	    // InternalRoboML.g:2347:5: ( (lv_rightExpr_6_0= ruleAtomicExpression ) )
            	    // InternalRoboML.g:2348:6: (lv_rightExpr_6_0= ruleAtomicExpression )
            	    {
            	    // InternalRoboML.g:2348:6: (lv_rightExpr_6_0= ruleAtomicExpression )
            	    // InternalRoboML.g:2349:7: lv_rightExpr_6_0= ruleAtomicExpression
            	    {

            	    							newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getRightExprAtomicExpressionParserRuleCall_1_1_2_0());
            	    						
            	    pushFollow(FOLLOW_28);
            	    lv_rightExpr_6_0=ruleAtomicExpression();

            	    state._fsp--;


            	    							if (current==null) {
            	    								current = createModelElementForParent(grammarAccess.getMultiplicativeExpressionRule());
            	    							}
            	    							set(
            	    								current,
            	    								"rightExpr",
            	    								lv_rightExpr_6_0,
            	    								"fr.istic.roboml.RoboML.AtomicExpression");
            	    							afterParserOrEnumRuleCall();
            	    						

            	    }


            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop29;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMultiplicativeExpression"


    // $ANTLR start "entryRuleAtomicExpression"
    // InternalRoboML.g:2372:1: entryRuleAtomicExpression returns [EObject current=null] : iv_ruleAtomicExpression= ruleAtomicExpression EOF ;
    public final EObject entryRuleAtomicExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAtomicExpression = null;


        try {
            // InternalRoboML.g:2372:57: (iv_ruleAtomicExpression= ruleAtomicExpression EOF )
            // InternalRoboML.g:2373:2: iv_ruleAtomicExpression= ruleAtomicExpression EOF
            {
             newCompositeNode(grammarAccess.getAtomicExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAtomicExpression=ruleAtomicExpression();

            state._fsp--;

             current =iv_ruleAtomicExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAtomicExpression"


    // $ANTLR start "ruleAtomicExpression"
    // InternalRoboML.g:2379:1: ruleAtomicExpression returns [EObject current=null] : ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | this_FuncCall_5= ruleFuncCall | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter ) ;
    public final EObject ruleAtomicExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject this_Expression_1 = null;

        EObject this_NumberConst_3 = null;

        EObject this_BooleanConst_4 = null;

        EObject this_FuncCall_5 = null;

        EObject this_VarCallExpr_6 = null;

        EObject this_ObstacleDistanceGetter_7 = null;

        EObject this_TimeGetter_8 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2385:2: ( ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | this_FuncCall_5= ruleFuncCall | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter ) )
            // InternalRoboML.g:2386:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | this_FuncCall_5= ruleFuncCall | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )
            {
            // InternalRoboML.g:2386:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | this_FuncCall_5= ruleFuncCall | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )
            int alt30=7;
            alt30 = dfa30.predict(input);
            switch (alt30) {
                case 1 :
                    // InternalRoboML.g:2387:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    {
                    // InternalRoboML.g:2387:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    // InternalRoboML.g:2388:4: otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')'
                    {
                    otherlv_0=(Token)match(input,12,FOLLOW_15); 

                    				newLeafNode(otherlv_0, grammarAccess.getAtomicExpressionAccess().getLeftParenthesisKeyword_0_0());
                    			

                    				newCompositeNode(grammarAccess.getAtomicExpressionAccess().getExpressionParserRuleCall_0_1());
                    			
                    pushFollow(FOLLOW_14);
                    this_Expression_1=ruleExpression();

                    state._fsp--;


                    				current = this_Expression_1;
                    				afterParserOrEnumRuleCall();
                    			
                    otherlv_2=(Token)match(input,14,FOLLOW_2); 

                    				newLeafNode(otherlv_2, grammarAccess.getAtomicExpressionAccess().getRightParenthesisKeyword_0_2());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRoboML.g:2406:3: this_NumberConst_3= ruleNumberConst
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getNumberConstParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_NumberConst_3=ruleNumberConst();

                    state._fsp--;


                    			current = this_NumberConst_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:2415:3: this_BooleanConst_4= ruleBooleanConst
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getBooleanConstParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_BooleanConst_4=ruleBooleanConst();

                    state._fsp--;


                    			current = this_BooleanConst_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalRoboML.g:2424:3: this_FuncCall_5= ruleFuncCall
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getFuncCallParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_FuncCall_5=ruleFuncCall();

                    state._fsp--;


                    			current = this_FuncCall_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalRoboML.g:2433:3: this_VarCallExpr_6= ruleVarCallExpr
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getVarCallExprParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_VarCallExpr_6=ruleVarCallExpr();

                    state._fsp--;


                    			current = this_VarCallExpr_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalRoboML.g:2442:3: this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getObstacleDistanceGetterParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_ObstacleDistanceGetter_7=ruleObstacleDistanceGetter();

                    state._fsp--;


                    			current = this_ObstacleDistanceGetter_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalRoboML.g:2451:3: this_TimeGetter_8= ruleTimeGetter
                    {

                    			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getTimeGetterParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_TimeGetter_8=ruleTimeGetter();

                    state._fsp--;


                    			current = this_TimeGetter_8;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAtomicExpression"


    // $ANTLR start "entryRuleObstacleDistanceGetter"
    // InternalRoboML.g:2463:1: entryRuleObstacleDistanceGetter returns [EObject current=null] : iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF ;
    public final EObject entryRuleObstacleDistanceGetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObstacleDistanceGetter = null;


        try {
            // InternalRoboML.g:2463:63: (iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF )
            // InternalRoboML.g:2464:2: iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF
            {
             newCompositeNode(grammarAccess.getObstacleDistanceGetterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleObstacleDistanceGetter=ruleObstacleDistanceGetter();

            state._fsp--;

             current =iv_ruleObstacleDistanceGetter; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleObstacleDistanceGetter"


    // $ANTLR start "ruleObstacleDistanceGetter"
    // InternalRoboML.g:2470:1: ruleObstacleDistanceGetter returns [EObject current=null] : (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleObstacleDistanceGetter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        EObject lv_distanceUnit_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2476:2: ( (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:2477:2: (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:2477:2: (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:2478:3: otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,44,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getObstacleDistanceGetterAccess().getGetDistanceKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_14); 

            			newLeafNode(otherlv_1, grammarAccess.getObstacleDistanceGetterAccess().getLeftParenthesisKeyword_1());
            		
            otherlv_2=(Token)match(input,14,FOLLOW_20); 

            			newLeafNode(otherlv_2, grammarAccess.getObstacleDistanceGetterAccess().getRightParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,27,FOLLOW_21); 

            			newLeafNode(otherlv_3, grammarAccess.getObstacleDistanceGetterAccess().getInKeyword_3());
            		
            // InternalRoboML.g:2494:3: ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            // InternalRoboML.g:2495:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:2495:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            // InternalRoboML.g:2496:5: lv_distanceUnit_4_0= ruleDistanceUnit
            {

            					newCompositeNode(grammarAccess.getObstacleDistanceGetterAccess().getDistanceUnitDistanceUnitParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_distanceUnit_4_0=ruleDistanceUnit();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getObstacleDistanceGetterRule());
            					}
            					set(
            						current,
            						"distanceUnit",
            						lv_distanceUnit_4_0,
            						"fr.istic.roboml.RoboML.DistanceUnit");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleObstacleDistanceGetter"


    // $ANTLR start "entryRuleTimeGetter"
    // InternalRoboML.g:2517:1: entryRuleTimeGetter returns [EObject current=null] : iv_ruleTimeGetter= ruleTimeGetter EOF ;
    public final EObject entryRuleTimeGetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTimeGetter = null;


        try {
            // InternalRoboML.g:2517:51: (iv_ruleTimeGetter= ruleTimeGetter EOF )
            // InternalRoboML.g:2518:2: iv_ruleTimeGetter= ruleTimeGetter EOF
            {
             newCompositeNode(grammarAccess.getTimeGetterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTimeGetter=ruleTimeGetter();

            state._fsp--;

             current =iv_ruleTimeGetter; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTimeGetter"


    // $ANTLR start "ruleTimeGetter"
    // InternalRoboML.g:2524:1: ruleTimeGetter returns [EObject current=null] : ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' ) ;
    public final EObject ruleTimeGetter() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalRoboML.g:2530:2: ( ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' ) )
            // InternalRoboML.g:2531:2: ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' )
            {
            // InternalRoboML.g:2531:2: ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' )
            // InternalRoboML.g:2532:3: () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')'
            {
            // InternalRoboML.g:2532:3: ()
            // InternalRoboML.g:2533:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getTimeGetterAccess().getTimeGetterAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,45,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getTimeGetterAccess().getGetTimestampKeyword_1());
            		
            otherlv_2=(Token)match(input,12,FOLLOW_14); 

            			newLeafNode(otherlv_2, grammarAccess.getTimeGetterAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getTimeGetterAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTimeGetter"


    // $ANTLR start "entryRuleBooleanConst"
    // InternalRoboML.g:2555:1: entryRuleBooleanConst returns [EObject current=null] : iv_ruleBooleanConst= ruleBooleanConst EOF ;
    public final EObject entryRuleBooleanConst() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBooleanConst = null;


        try {
            // InternalRoboML.g:2555:53: (iv_ruleBooleanConst= ruleBooleanConst EOF )
            // InternalRoboML.g:2556:2: iv_ruleBooleanConst= ruleBooleanConst EOF
            {
             newCompositeNode(grammarAccess.getBooleanConstRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBooleanConst=ruleBooleanConst();

            state._fsp--;

             current =iv_ruleBooleanConst; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBooleanConst"


    // $ANTLR start "ruleBooleanConst"
    // InternalRoboML.g:2562:1: ruleBooleanConst returns [EObject current=null] : ( (lv_value_0_0= ruleEBoolean ) ) ;
    public final EObject ruleBooleanConst() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2568:2: ( ( (lv_value_0_0= ruleEBoolean ) ) )
            // InternalRoboML.g:2569:2: ( (lv_value_0_0= ruleEBoolean ) )
            {
            // InternalRoboML.g:2569:2: ( (lv_value_0_0= ruleEBoolean ) )
            // InternalRoboML.g:2570:3: (lv_value_0_0= ruleEBoolean )
            {
            // InternalRoboML.g:2570:3: (lv_value_0_0= ruleEBoolean )
            // InternalRoboML.g:2571:4: lv_value_0_0= ruleEBoolean
            {

            				newCompositeNode(grammarAccess.getBooleanConstAccess().getValueEBooleanParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleEBoolean();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getBooleanConstRule());
            				}
            				set(
            					current,
            					"value",
            					lv_value_0_0 != null,
            					"fr.istic.roboml.RoboML.EBoolean");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBooleanConst"


    // $ANTLR start "entryRuleNumberConst"
    // InternalRoboML.g:2591:1: entryRuleNumberConst returns [EObject current=null] : iv_ruleNumberConst= ruleNumberConst EOF ;
    public final EObject entryRuleNumberConst() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNumberConst = null;


        try {
            // InternalRoboML.g:2591:52: (iv_ruleNumberConst= ruleNumberConst EOF )
            // InternalRoboML.g:2592:2: iv_ruleNumberConst= ruleNumberConst EOF
            {
             newCompositeNode(grammarAccess.getNumberConstRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNumberConst=ruleNumberConst();

            state._fsp--;

             current =iv_ruleNumberConst; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNumberConst"


    // $ANTLR start "ruleNumberConst"
    // InternalRoboML.g:2598:1: ruleNumberConst returns [EObject current=null] : ( (lv_value_0_0= ruleEInt ) ) ;
    public final EObject ruleNumberConst() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2604:2: ( ( (lv_value_0_0= ruleEInt ) ) )
            // InternalRoboML.g:2605:2: ( (lv_value_0_0= ruleEInt ) )
            {
            // InternalRoboML.g:2605:2: ( (lv_value_0_0= ruleEInt ) )
            // InternalRoboML.g:2606:3: (lv_value_0_0= ruleEInt )
            {
            // InternalRoboML.g:2606:3: (lv_value_0_0= ruleEInt )
            // InternalRoboML.g:2607:4: lv_value_0_0= ruleEInt
            {

            				newCompositeNode(grammarAccess.getNumberConstAccess().getValueEIntParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleEInt();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getNumberConstRule());
            				}
            				set(
            					current,
            					"value",
            					lv_value_0_0,
            					"fr.istic.roboml.RoboML.EInt");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNumberConst"


    // $ANTLR start "entryRuleEBoolean"
    // InternalRoboML.g:2627:1: entryRuleEBoolean returns [String current=null] : iv_ruleEBoolean= ruleEBoolean EOF ;
    public final String entryRuleEBoolean() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEBoolean = null;


        try {
            // InternalRoboML.g:2627:48: (iv_ruleEBoolean= ruleEBoolean EOF )
            // InternalRoboML.g:2628:2: iv_ruleEBoolean= ruleEBoolean EOF
            {
             newCompositeNode(grammarAccess.getEBooleanRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEBoolean=ruleEBoolean();

            state._fsp--;

             current =iv_ruleEBoolean.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEBoolean"


    // $ANTLR start "ruleEBoolean"
    // InternalRoboML.g:2634:1: ruleEBoolean returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleEBoolean() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalRoboML.g:2640:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalRoboML.g:2641:2: (kw= 'true' | kw= 'false' )
            {
            // InternalRoboML.g:2641:2: (kw= 'true' | kw= 'false' )
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==46) ) {
                alt31=1;
            }
            else if ( (LA31_0==47) ) {
                alt31=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }
            switch (alt31) {
                case 1 :
                    // InternalRoboML.g:2642:3: kw= 'true'
                    {
                    kw=(Token)match(input,46,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEBooleanAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:2648:3: kw= 'false'
                    {
                    kw=(Token)match(input,47,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEBooleanAccess().getFalseKeyword_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEBoolean"


    // $ANTLR start "entryRuleEInt"
    // InternalRoboML.g:2657:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalRoboML.g:2657:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalRoboML.g:2658:2: iv_ruleEInt= ruleEInt EOF
            {
             newCompositeNode(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;

             current =iv_ruleEInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalRoboML.g:2664:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2670:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalRoboML.g:2671:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalRoboML.g:2671:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalRoboML.g:2672:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalRoboML.g:2672:3: (kw= '-' )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==41) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalRoboML.g:2673:4: kw= '-'
                    {
                    kw=(Token)match(input,41,FOLLOW_29); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleCentimeters"
    // InternalRoboML.g:2690:1: entryRuleCentimeters returns [EObject current=null] : iv_ruleCentimeters= ruleCentimeters EOF ;
    public final EObject entryRuleCentimeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCentimeters = null;


        try {
            // InternalRoboML.g:2690:52: (iv_ruleCentimeters= ruleCentimeters EOF )
            // InternalRoboML.g:2691:2: iv_ruleCentimeters= ruleCentimeters EOF
            {
             newCompositeNode(grammarAccess.getCentimetersRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCentimeters=ruleCentimeters();

            state._fsp--;

             current =iv_ruleCentimeters; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCentimeters"


    // $ANTLR start "ruleCentimeters"
    // InternalRoboML.g:2697:1: ruleCentimeters returns [EObject current=null] : ( () otherlv_1= 'cm' ) ;
    public final EObject ruleCentimeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2703:2: ( ( () otherlv_1= 'cm' ) )
            // InternalRoboML.g:2704:2: ( () otherlv_1= 'cm' )
            {
            // InternalRoboML.g:2704:2: ( () otherlv_1= 'cm' )
            // InternalRoboML.g:2705:3: () otherlv_1= 'cm'
            {
            // InternalRoboML.g:2705:3: ()
            // InternalRoboML.g:2706:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getCentimetersAccess().getCentimetersAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,48,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getCentimetersAccess().getCmKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCentimeters"


    // $ANTLR start "entryRuleMeters"
    // InternalRoboML.g:2720:1: entryRuleMeters returns [EObject current=null] : iv_ruleMeters= ruleMeters EOF ;
    public final EObject entryRuleMeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMeters = null;


        try {
            // InternalRoboML.g:2720:47: (iv_ruleMeters= ruleMeters EOF )
            // InternalRoboML.g:2721:2: iv_ruleMeters= ruleMeters EOF
            {
             newCompositeNode(grammarAccess.getMetersRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMeters=ruleMeters();

            state._fsp--;

             current =iv_ruleMeters; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMeters"


    // $ANTLR start "ruleMeters"
    // InternalRoboML.g:2727:1: ruleMeters returns [EObject current=null] : ( () otherlv_1= 'm' ) ;
    public final EObject ruleMeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2733:2: ( ( () otherlv_1= 'm' ) )
            // InternalRoboML.g:2734:2: ( () otherlv_1= 'm' )
            {
            // InternalRoboML.g:2734:2: ( () otherlv_1= 'm' )
            // InternalRoboML.g:2735:3: () otherlv_1= 'm'
            {
            // InternalRoboML.g:2735:3: ()
            // InternalRoboML.g:2736:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getMetersAccess().getMetersAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,49,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getMetersAccess().getMKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMeters"


    // $ANTLR start "entryRuleMillimeters"
    // InternalRoboML.g:2750:1: entryRuleMillimeters returns [EObject current=null] : iv_ruleMillimeters= ruleMillimeters EOF ;
    public final EObject entryRuleMillimeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMillimeters = null;


        try {
            // InternalRoboML.g:2750:52: (iv_ruleMillimeters= ruleMillimeters EOF )
            // InternalRoboML.g:2751:2: iv_ruleMillimeters= ruleMillimeters EOF
            {
             newCompositeNode(grammarAccess.getMillimetersRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMillimeters=ruleMillimeters();

            state._fsp--;

             current =iv_ruleMillimeters; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMillimeters"


    // $ANTLR start "ruleMillimeters"
    // InternalRoboML.g:2757:1: ruleMillimeters returns [EObject current=null] : ( () otherlv_1= 'mm' ) ;
    public final EObject ruleMillimeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2763:2: ( ( () otherlv_1= 'mm' ) )
            // InternalRoboML.g:2764:2: ( () otherlv_1= 'mm' )
            {
            // InternalRoboML.g:2764:2: ( () otherlv_1= 'mm' )
            // InternalRoboML.g:2765:3: () otherlv_1= 'mm'
            {
            // InternalRoboML.g:2765:3: ()
            // InternalRoboML.g:2766:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getMillimetersAccess().getMillimetersAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,50,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getMillimetersAccess().getMmKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMillimeters"


    // $ANTLR start "entryRuleVoidType"
    // InternalRoboML.g:2780:1: entryRuleVoidType returns [EObject current=null] : iv_ruleVoidType= ruleVoidType EOF ;
    public final EObject entryRuleVoidType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVoidType = null;


        try {
            // InternalRoboML.g:2780:49: (iv_ruleVoidType= ruleVoidType EOF )
            // InternalRoboML.g:2781:2: iv_ruleVoidType= ruleVoidType EOF
            {
             newCompositeNode(grammarAccess.getVoidTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleVoidType=ruleVoidType();

            state._fsp--;

             current =iv_ruleVoidType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleVoidType"


    // $ANTLR start "ruleVoidType"
    // InternalRoboML.g:2787:1: ruleVoidType returns [EObject current=null] : ( () otherlv_1= 'void' ) ;
    public final EObject ruleVoidType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2793:2: ( ( () otherlv_1= 'void' ) )
            // InternalRoboML.g:2794:2: ( () otherlv_1= 'void' )
            {
            // InternalRoboML.g:2794:2: ( () otherlv_1= 'void' )
            // InternalRoboML.g:2795:3: () otherlv_1= 'void'
            {
            // InternalRoboML.g:2795:3: ()
            // InternalRoboML.g:2796:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getVoidTypeAccess().getVoidTypeAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,51,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getVoidTypeAccess().getVoidKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVoidType"

    // Delegated rules


    protected DFA5 dfa5 = new DFA5(this);
    protected DFA30 dfa30 = new DFA30(this);
    static final String dfa_1s = "\20\uffff";
    static final String dfa_2s = "\1\4\2\uffff\2\14\13\uffff";
    static final String dfa_3s = "\1\41\2\uffff\2\26\13\uffff";
    static final String dfa_4s = "\1\uffff\1\1\1\2\2\uffff\1\4\1\5\1\6\1\7\1\10\1\11\1\12\1\13\1\14\1\3\1\15";
    static final String dfa_5s = "\20\uffff}>";
    static final String[] dfa_6s = {
            "\1\3\1\4\16\uffff\1\1\1\2\1\uffff\1\5\1\uffff\1\6\1\7\1\uffff\1\10\1\11\1\12\1\13\1\14\1\15",
            "",
            "",
            "\1\17\11\uffff\1\16",
            "\1\17\11\uffff\1\16",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final char[] dfa_2 = DFA.unpackEncodedStringToUnsignedChars(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final short[] dfa_4 = DFA.unpackEncodedString(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[][] dfa_6 = unpackEncodedStringArray(dfa_6s);

    class DFA5 extends DFA {

        public DFA5(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 5;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "196:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )";
        }
    }
    static final String dfa_7s = "\12\uffff";
    static final String dfa_8s = "\4\uffff\2\11\4\uffff";
    static final String dfa_9s = "\1\4\3\uffff\2\4\4\uffff";
    static final String dfa_10s = "\1\57\3\uffff\2\53\4\uffff";
    static final String dfa_11s = "\1\uffff\1\1\1\2\1\3\2\uffff\1\6\1\7\1\4\1\5";
    static final String dfa_12s = "\12\uffff}>";
    static final String[] dfa_13s = {
            "\1\4\1\5\1\2\5\uffff\1\1\34\uffff\1\2\2\uffff\1\6\1\7\2\3",
            "",
            "",
            "",
            "\2\11\6\uffff\1\10\4\11\3\uffff\2\11\1\uffff\1\11\1\uffff\23\11",
            "\2\11\6\uffff\1\10\4\11\3\uffff\2\11\1\uffff\1\11\1\uffff\23\11",
            "",
            "",
            "",
            ""
    };

    static final short[] dfa_7 = DFA.unpackEncodedString(dfa_7s);
    static final short[] dfa_8 = DFA.unpackEncodedString(dfa_8s);
    static final char[] dfa_9 = DFA.unpackEncodedStringToUnsignedChars(dfa_9s);
    static final char[] dfa_10 = DFA.unpackEncodedStringToUnsignedChars(dfa_10s);
    static final short[] dfa_11 = DFA.unpackEncodedString(dfa_11s);
    static final short[] dfa_12 = DFA.unpackEncodedString(dfa_12s);
    static final short[][] dfa_13 = unpackEncodedStringArray(dfa_13s);

    class DFA30 extends DFA {

        public DFA30(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 30;
            this.eot = dfa_7;
            this.eof = dfa_8;
            this.min = dfa_9;
            this.max = dfa_10;
            this.accept = dfa_11;
            this.special = dfa_12;
            this.transition = dfa_13;
        }
        public String getDescription() {
            return "2386:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | this_FuncCall_5= ruleFuncCall | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000802L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x00080000000C0000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x00080000000C4000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000006000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x00000003F6B10030L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0008000000000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000F203F6B01070L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x00000003F6B00030L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001000002L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0007000000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000F203F6B05070L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000400000002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000800000002L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000003000000002L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x000000C000000002L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000030000000002L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x00000C0000000002L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000040L});

}