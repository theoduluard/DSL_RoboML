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
import java.util.Map;
import java.util.HashMap;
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
        	return "RoboMLProgram";
       	}

       	@Override
       	protected RoboMLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleRoboMLProgram"
    // InternalRoboML.g:64:1: entryRuleRoboMLProgram returns [EObject current=null] : iv_ruleRoboMLProgram= ruleRoboMLProgram EOF ;
    public final EObject entryRuleRoboMLProgram() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRoboMLProgram = null;


        try {
            // InternalRoboML.g:64:54: (iv_ruleRoboMLProgram= ruleRoboMLProgram EOF )
            // InternalRoboML.g:65:2: iv_ruleRoboMLProgram= ruleRoboMLProgram EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getRoboMLProgramRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleRoboMLProgram=ruleRoboMLProgram();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleRoboMLProgram; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // $ANTLR end "entryRuleRoboMLProgram"


    // $ANTLR start "ruleRoboMLProgram"
    // InternalRoboML.g:71:1: ruleRoboMLProgram returns [EObject current=null] : ( ( (lv_function_0_0= ruleFunc ) )* ( (lv_entryFunction_1_0= ruleEntryFunc ) ) ( (lv_function_2_0= ruleFunc ) )* ) ;
    public final EObject ruleRoboMLProgram() throws RecognitionException {
        EObject current = null;

        EObject lv_function_0_0 = null;

        EObject lv_entryFunction_1_0 = null;

        EObject lv_function_2_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:77:2: ( ( ( (lv_function_0_0= ruleFunc ) )* ( (lv_entryFunction_1_0= ruleEntryFunc ) ) ( (lv_function_2_0= ruleFunc ) )* ) )
            // InternalRoboML.g:78:2: ( ( (lv_function_0_0= ruleFunc ) )* ( (lv_entryFunction_1_0= ruleEntryFunc ) ) ( (lv_function_2_0= ruleFunc ) )* )
            {
            // InternalRoboML.g:78:2: ( ( (lv_function_0_0= ruleFunc ) )* ( (lv_entryFunction_1_0= ruleEntryFunc ) ) ( (lv_function_2_0= ruleFunc ) )* )
            // InternalRoboML.g:79:3: ( (lv_function_0_0= ruleFunc ) )* ( (lv_entryFunction_1_0= ruleEntryFunc ) ) ( (lv_function_2_0= ruleFunc ) )*
            {
            // InternalRoboML.g:79:3: ( (lv_function_0_0= ruleFunc ) )*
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
            	    // InternalRoboML.g:80:4: (lv_function_0_0= ruleFunc )
            	    {
            	    // InternalRoboML.g:80:4: (lv_function_0_0= ruleFunc )
            	    // InternalRoboML.g:81:5: lv_function_0_0= ruleFunc
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getRoboMLProgramAccess().getFunctionFuncParserRuleCall_0_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_3);
            	    lv_function_0_0=ruleFunc();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getRoboMLProgramRule());
            	      					}
            	      					add(
            	      						current,
            	      						"function",
            	      						lv_function_0_0,
            	      						"fr.istic.roboml.RoboML.Func");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalRoboML.g:98:3: ( (lv_entryFunction_1_0= ruleEntryFunc ) )
            // InternalRoboML.g:99:4: (lv_entryFunction_1_0= ruleEntryFunc )
            {
            // InternalRoboML.g:99:4: (lv_entryFunction_1_0= ruleEntryFunc )
            // InternalRoboML.g:100:5: lv_entryFunction_1_0= ruleEntryFunc
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getRoboMLProgramAccess().getEntryFunctionEntryFuncParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_4);
            lv_entryFunction_1_0=ruleEntryFunc();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getRoboMLProgramRule());
              					}
              					set(
              						current,
              						"entryFunction",
              						lv_entryFunction_1_0,
              						"fr.istic.roboml.RoboML.EntryFunc");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            // InternalRoboML.g:117:3: ( (lv_function_2_0= ruleFunc ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==11) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalRoboML.g:118:4: (lv_function_2_0= ruleFunc )
            	    {
            	    // InternalRoboML.g:118:4: (lv_function_2_0= ruleFunc )
            	    // InternalRoboML.g:119:5: lv_function_2_0= ruleFunc
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getRoboMLProgramAccess().getFunctionFuncParserRuleCall_2_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_4);
            	    lv_function_2_0=ruleFunc();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getRoboMLProgramRule());
            	      					}
            	      					add(
            	      						current,
            	      						"function",
            	      						lv_function_2_0,
            	      						"fr.istic.roboml.RoboML.Func");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleRoboMLProgram"


    // $ANTLR start "entryRuleStatement"
    // InternalRoboML.g:140:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalRoboML.g:140:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalRoboML.g:141:2: iv_ruleStatement= ruleStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:147:1: ruleStatement returns [EObject current=null] : (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt ) ;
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
            // InternalRoboML.g:153:2: ( (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt ) )
            // InternalRoboML.g:154:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )
            {
            // InternalRoboML.g:154:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )
            int alt3=13;
            alt3 = dfa3.predict(input);
            switch (alt3) {
                case 1 :
                    // InternalRoboML.g:155:3: this_Return_0= ruleReturn
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getReturnParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Return_0=ruleReturn();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Return_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:164:3: this_VarDecl_1= ruleVarDecl
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getVarDeclParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_VarDecl_1=ruleVarDecl();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_VarDecl_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:173:3: this_VarAssign_2= ruleVarAssign
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getVarAssignParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_VarAssign_2=ruleVarAssign();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_VarAssign_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalRoboML.g:182:3: this_If_3= ruleIf
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getIfParserRuleCall_3());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_If_3=ruleIf();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_If_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 5 :
                    // InternalRoboML.g:191:3: this_Loop_4= ruleLoop
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getLoopParserRuleCall_4());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Loop_4=ruleLoop();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Loop_4;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 6 :
                    // InternalRoboML.g:200:3: this_SpeedSetter_5= ruleSpeedSetter
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getSpeedSetterParserRuleCall_5());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_SpeedSetter_5=ruleSpeedSetter();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_SpeedSetter_5;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 7 :
                    // InternalRoboML.g:209:3: this_Unclock_6= ruleUnclock
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getUnclockParserRuleCall_6());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Unclock_6=ruleUnclock();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Unclock_6;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 8 :
                    // InternalRoboML.g:218:3: this_Clock_7= ruleClock
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getClockParserRuleCall_7());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Clock_7=ruleClock();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Clock_7;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 9 :
                    // InternalRoboML.g:227:3: this_Right_8= ruleRight
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getRightParserRuleCall_8());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Right_8=ruleRight();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Right_8;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 10 :
                    // InternalRoboML.g:236:3: this_Left_9= ruleLeft
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getLeftParserRuleCall_9());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Left_9=ruleLeft();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Left_9;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 11 :
                    // InternalRoboML.g:245:3: this_Forward_10= ruleForward
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getForwardParserRuleCall_10());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Forward_10=ruleForward();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Forward_10;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 12 :
                    // InternalRoboML.g:254:3: this_Backward_11= ruleBackward
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getBackwardParserRuleCall_11());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Backward_11=ruleBackward();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Backward_11;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 13 :
                    // InternalRoboML.g:263:3: this_CallStmt_12= ruleCallStmt
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getCallStmtParserRuleCall_12());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_CallStmt_12=ruleCallStmt();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_CallStmt_12;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleType"
    // InternalRoboML.g:275:1: entryRuleType returns [EObject current=null] : iv_ruleType= ruleType EOF ;
    public final EObject entryRuleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleType = null;


        try {
            // InternalRoboML.g:275:45: (iv_ruleType= ruleType EOF )
            // InternalRoboML.g:276:2: iv_ruleType= ruleType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleType=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:282:1: ruleType returns [EObject current=null] : (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType ) ;
    public final EObject ruleType() throws RecognitionException {
        EObject current = null;

        EObject this_VoidType_0 = null;

        EObject this_NumberType_1 = null;

        EObject this_BooleanType_2 = null;



        	enterRule();

        try {
            // InternalRoboML.g:288:2: ( (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType ) )
            // InternalRoboML.g:289:2: (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType )
            {
            // InternalRoboML.g:289:2: (this_VoidType_0= ruleVoidType | this_NumberType_1= ruleNumberType | this_BooleanType_2= ruleBooleanType )
            int alt4=3;
            switch ( input.LA(1) ) {
            case 51:
                {
                alt4=1;
                }
                break;
            case 18:
                {
                alt4=2;
                }
                break;
            case 19:
                {
                alt4=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalRoboML.g:290:3: this_VoidType_0= ruleVoidType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getTypeAccess().getVoidTypeParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_VoidType_0=ruleVoidType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_VoidType_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:299:3: this_NumberType_1= ruleNumberType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getTypeAccess().getNumberTypeParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_NumberType_1=ruleNumberType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_NumberType_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:308:3: this_BooleanType_2= ruleBooleanType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getTypeAccess().getBooleanTypeParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BooleanType_2=ruleBooleanType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BooleanType_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleType"


    // $ANTLR start "entryRuleDatatype"
    // InternalRoboML.g:320:1: entryRuleDatatype returns [EObject current=null] : iv_ruleDatatype= ruleDatatype EOF ;
    public final EObject entryRuleDatatype() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDatatype = null;


        try {
            // InternalRoboML.g:320:49: (iv_ruleDatatype= ruleDatatype EOF )
            // InternalRoboML.g:321:2: iv_ruleDatatype= ruleDatatype EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getDatatypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleDatatype=ruleDatatype();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleDatatype; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:327:1: ruleDatatype returns [EObject current=null] : (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType ) ;
    public final EObject ruleDatatype() throws RecognitionException {
        EObject current = null;

        EObject this_NumberType_0 = null;

        EObject this_BooleanType_1 = null;



        	enterRule();

        try {
            // InternalRoboML.g:333:2: ( (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType ) )
            // InternalRoboML.g:334:2: (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType )
            {
            // InternalRoboML.g:334:2: (this_NumberType_0= ruleNumberType | this_BooleanType_1= ruleBooleanType )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            else if ( (LA5_0==19) ) {
                alt5=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalRoboML.g:335:3: this_NumberType_0= ruleNumberType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getDatatypeAccess().getNumberTypeParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_NumberType_0=ruleNumberType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_NumberType_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:344:3: this_BooleanType_1= ruleBooleanType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getDatatypeAccess().getBooleanTypeParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BooleanType_1=ruleBooleanType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BooleanType_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleDatatype"


    // $ANTLR start "entryRuleExpression"
    // InternalRoboML.g:356:1: entryRuleExpression returns [EObject current=null] : iv_ruleExpression= ruleExpression EOF ;
    public final EObject entryRuleExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpression = null;


        try {
            // InternalRoboML.g:356:51: (iv_ruleExpression= ruleExpression EOF )
            // InternalRoboML.g:357:2: iv_ruleExpression= ruleExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleExpression=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:363:1: ruleExpression returns [EObject current=null] : this_OrExpression_0= ruleOrExpression ;
    public final EObject ruleExpression() throws RecognitionException {
        EObject current = null;

        EObject this_OrExpression_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:369:2: (this_OrExpression_0= ruleOrExpression )
            // InternalRoboML.g:370:2: this_OrExpression_0= ruleOrExpression
            {
            if ( state.backtracking==0 ) {

              		newCompositeNode(grammarAccess.getExpressionAccess().getOrExpressionParserRuleCall());
              	
            }
            pushFollow(FOLLOW_2);
            this_OrExpression_0=ruleOrExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              		current = this_OrExpression_0;
              		afterParserOrEnumRuleCall();
              	
            }

            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleExpression"


    // $ANTLR start "entryRuleDistanceUnit"
    // InternalRoboML.g:381:1: entryRuleDistanceUnit returns [EObject current=null] : iv_ruleDistanceUnit= ruleDistanceUnit EOF ;
    public final EObject entryRuleDistanceUnit() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDistanceUnit = null;


        try {
            // InternalRoboML.g:381:53: (iv_ruleDistanceUnit= ruleDistanceUnit EOF )
            // InternalRoboML.g:382:2: iv_ruleDistanceUnit= ruleDistanceUnit EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getDistanceUnitRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleDistanceUnit=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleDistanceUnit; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:388:1: ruleDistanceUnit returns [EObject current=null] : (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters ) ;
    public final EObject ruleDistanceUnit() throws RecognitionException {
        EObject current = null;

        EObject this_Centimeters_0 = null;

        EObject this_Meters_1 = null;

        EObject this_Millimeters_2 = null;



        	enterRule();

        try {
            // InternalRoboML.g:394:2: ( (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters ) )
            // InternalRoboML.g:395:2: (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters )
            {
            // InternalRoboML.g:395:2: (this_Centimeters_0= ruleCentimeters | this_Meters_1= ruleMeters | this_Millimeters_2= ruleMillimeters )
            int alt6=3;
            switch ( input.LA(1) ) {
            case 48:
                {
                alt6=1;
                }
                break;
            case 49:
                {
                alt6=2;
                }
                break;
            case 50:
                {
                alt6=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalRoboML.g:396:3: this_Centimeters_0= ruleCentimeters
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getDistanceUnitAccess().getCentimetersParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Centimeters_0=ruleCentimeters();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Centimeters_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:405:3: this_Meters_1= ruleMeters
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getDistanceUnitAccess().getMetersParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Meters_1=ruleMeters();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Meters_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:414:3: this_Millimeters_2= ruleMillimeters
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getDistanceUnitAccess().getMillimetersParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Millimeters_2=ruleMillimeters();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Millimeters_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleDistanceUnit"


    // $ANTLR start "entryRuleFunc"
    // InternalRoboML.g:426:1: entryRuleFunc returns [EObject current=null] : iv_ruleFunc= ruleFunc EOF ;
    public final EObject entryRuleFunc() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFunc = null;


        try {
            // InternalRoboML.g:426:45: (iv_ruleFunc= ruleFunc EOF )
            // InternalRoboML.g:427:2: iv_ruleFunc= ruleFunc EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getFuncRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleFunc=ruleFunc();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleFunc; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // $ANTLR end "entryRuleFunc"


    // $ANTLR start "ruleFunc"
    // InternalRoboML.g:433:1: ruleFunc returns [EObject current=null] : (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( (lv_statement_9_0= ruleStatement ) )* otherlv_10= '}' ) ;
    public final EObject ruleFunc() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        EObject lv_type_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_parameter_4_0 = null;

        EObject lv_parameter_6_0 = null;

        EObject lv_statement_9_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:439:2: ( (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( (lv_statement_9_0= ruleStatement ) )* otherlv_10= '}' ) )
            // InternalRoboML.g:440:2: (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( (lv_statement_9_0= ruleStatement ) )* otherlv_10= '}' )
            {
            // InternalRoboML.g:440:2: (otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( (lv_statement_9_0= ruleStatement ) )* otherlv_10= '}' )
            // InternalRoboML.g:441:3: otherlv_0= 'let' ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '(' ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )? otherlv_7= ')' otherlv_8= '{' ( (lv_statement_9_0= ruleStatement ) )* otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getFuncAccess().getLetKeyword_0());
              		
            }
            // InternalRoboML.g:445:3: ( (lv_type_1_0= ruleType ) )
            // InternalRoboML.g:446:4: (lv_type_1_0= ruleType )
            {
            // InternalRoboML.g:446:4: (lv_type_1_0= ruleType )
            // InternalRoboML.g:447:5: lv_type_1_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getFuncAccess().getTypeTypeParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_6);
            lv_type_1_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getFuncRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_1_0,
              						"fr.istic.roboml.RoboML.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            // InternalRoboML.g:464:3: ( (lv_name_2_0= ruleEString ) )
            // InternalRoboML.g:465:4: (lv_name_2_0= ruleEString )
            {
            // InternalRoboML.g:465:4: (lv_name_2_0= ruleEString )
            // InternalRoboML.g:466:5: lv_name_2_0= ruleEString
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getFuncAccess().getNameEStringParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_name_2_0=ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getFuncRule());
              					}
              					set(
              						current,
              						"name",
              						lv_name_2_0,
              						"fr.istic.roboml.RoboML.EString");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getFuncAccess().getLeftParenthesisKeyword_3());
              		
            }
            // InternalRoboML.g:487:3: ( ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )* )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( ((LA8_0>=18 && LA8_0<=19)) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalRoboML.g:488:4: ( (lv_parameter_4_0= ruleParameter ) ) (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )*
                    {
                    // InternalRoboML.g:488:4: ( (lv_parameter_4_0= ruleParameter ) )
                    // InternalRoboML.g:489:5: (lv_parameter_4_0= ruleParameter )
                    {
                    // InternalRoboML.g:489:5: (lv_parameter_4_0= ruleParameter )
                    // InternalRoboML.g:490:6: lv_parameter_4_0= ruleParameter
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFuncAccess().getParameterParameterParserRuleCall_4_0_0());
                      					
                    }
                    pushFollow(FOLLOW_9);
                    lv_parameter_4_0=ruleParameter();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFuncRule());
                      						}
                      						add(
                      							current,
                      							"parameter",
                      							lv_parameter_4_0,
                      							"fr.istic.roboml.RoboML.Parameter");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    // InternalRoboML.g:507:4: (otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) ) )*
                    loop7:
                    do {
                        int alt7=2;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0==13) ) {
                            alt7=1;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalRoboML.g:508:5: otherlv_5= ',' ( (lv_parameter_6_0= ruleParameter ) )
                    	    {
                    	    otherlv_5=(Token)match(input,13,FOLLOW_5); if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      					newLeafNode(otherlv_5, grammarAccess.getFuncAccess().getCommaKeyword_4_1_0());
                    	      				
                    	    }
                    	    // InternalRoboML.g:512:5: ( (lv_parameter_6_0= ruleParameter ) )
                    	    // InternalRoboML.g:513:6: (lv_parameter_6_0= ruleParameter )
                    	    {
                    	    // InternalRoboML.g:513:6: (lv_parameter_6_0= ruleParameter )
                    	    // InternalRoboML.g:514:7: lv_parameter_6_0= ruleParameter
                    	    {
                    	    if ( state.backtracking==0 ) {

                    	      							newCompositeNode(grammarAccess.getFuncAccess().getParameterParameterParserRuleCall_4_1_1_0());
                    	      						
                    	    }
                    	    pushFollow(FOLLOW_9);
                    	    lv_parameter_6_0=ruleParameter();

                    	    state._fsp--;
                    	    if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      							if (current==null) {
                    	      								current = createModelElementForParent(grammarAccess.getFuncRule());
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


                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_7=(Token)match(input,14,FOLLOW_10); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_7, grammarAccess.getFuncAccess().getRightParenthesisKeyword_5());
              		
            }
            otherlv_8=(Token)match(input,15,FOLLOW_11); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_8, grammarAccess.getFuncAccess().getLeftCurlyBracketKeyword_6());
              		
            }
            // InternalRoboML.g:541:3: ( (lv_statement_9_0= ruleStatement ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( ((LA9_0>=RULE_STRING && LA9_0<=RULE_ID)||(LA9_0>=20 && LA9_0<=21)||LA9_0==23||(LA9_0>=25 && LA9_0<=26)||(LA9_0>=28 && LA9_0<=33)) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalRoboML.g:542:4: (lv_statement_9_0= ruleStatement )
            	    {
            	    // InternalRoboML.g:542:4: (lv_statement_9_0= ruleStatement )
            	    // InternalRoboML.g:543:5: lv_statement_9_0= ruleStatement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getFuncAccess().getStatementStatementParserRuleCall_7_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_11);
            	    lv_statement_9_0=ruleStatement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getFuncRule());
            	      					}
            	      					add(
            	      						current,
            	      						"statement",
            	      						lv_statement_9_0,
            	      						"fr.istic.roboml.RoboML.Statement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_10=(Token)match(input,16,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_10, grammarAccess.getFuncAccess().getRightCurlyBracketKeyword_8());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleFunc"


    // $ANTLR start "entryRuleEntryFunc"
    // InternalRoboML.g:568:1: entryRuleEntryFunc returns [EObject current=null] : iv_ruleEntryFunc= ruleEntryFunc EOF ;
    public final EObject entryRuleEntryFunc() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEntryFunc = null;


        try {
            // InternalRoboML.g:568:50: (iv_ruleEntryFunc= ruleEntryFunc EOF )
            // InternalRoboML.g:569:2: iv_ruleEntryFunc= ruleEntryFunc EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEntryFuncRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEntryFunc=ruleEntryFunc();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEntryFunc; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // $ANTLR end "entryRuleEntryFunc"


    // $ANTLR start "ruleEntryFunc"
    // InternalRoboML.g:575:1: ruleEntryFunc returns [EObject current=null] : (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( (lv_statement_6_0= ruleStatement ) )* otherlv_7= '}' ) ;
    public final EObject ruleEntryFunc() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        EObject lv_voidtype_1_0 = null;

        EObject lv_statement_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:581:2: ( (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( (lv_statement_6_0= ruleStatement ) )* otherlv_7= '}' ) )
            // InternalRoboML.g:582:2: (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( (lv_statement_6_0= ruleStatement ) )* otherlv_7= '}' )
            {
            // InternalRoboML.g:582:2: (otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( (lv_statement_6_0= ruleStatement ) )* otherlv_7= '}' )
            // InternalRoboML.g:583:3: otherlv_0= 'let' ( (lv_voidtype_1_0= ruleVoidType ) ) otherlv_2= 'entry' otherlv_3= '(' otherlv_4= ')' otherlv_5= '{' ( (lv_statement_6_0= ruleStatement ) )* otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_12); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getEntryFuncAccess().getLetKeyword_0());
              		
            }
            // InternalRoboML.g:587:3: ( (lv_voidtype_1_0= ruleVoidType ) )
            // InternalRoboML.g:588:4: (lv_voidtype_1_0= ruleVoidType )
            {
            // InternalRoboML.g:588:4: (lv_voidtype_1_0= ruleVoidType )
            // InternalRoboML.g:589:5: lv_voidtype_1_0= ruleVoidType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getEntryFuncAccess().getVoidtypeVoidTypeParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_13);
            lv_voidtype_1_0=ruleVoidType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getEntryFuncRule());
              					}
              					set(
              						current,
              						"voidtype",
              						lv_voidtype_1_0,
              						"fr.istic.roboml.RoboML.VoidType");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getEntryFuncAccess().getEntryKeyword_2());
              		
            }
            otherlv_3=(Token)match(input,12,FOLLOW_14); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getEntryFuncAccess().getLeftParenthesisKeyword_3());
              		
            }
            otherlv_4=(Token)match(input,14,FOLLOW_10); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getEntryFuncAccess().getRightParenthesisKeyword_4());
              		
            }
            otherlv_5=(Token)match(input,15,FOLLOW_11); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getEntryFuncAccess().getLeftCurlyBracketKeyword_5());
              		
            }
            // InternalRoboML.g:622:3: ( (lv_statement_6_0= ruleStatement ) )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( ((LA10_0>=RULE_STRING && LA10_0<=RULE_ID)||(LA10_0>=20 && LA10_0<=21)||LA10_0==23||(LA10_0>=25 && LA10_0<=26)||(LA10_0>=28 && LA10_0<=33)) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalRoboML.g:623:4: (lv_statement_6_0= ruleStatement )
            	    {
            	    // InternalRoboML.g:623:4: (lv_statement_6_0= ruleStatement )
            	    // InternalRoboML.g:624:5: lv_statement_6_0= ruleStatement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getEntryFuncAccess().getStatementStatementParserRuleCall_6_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_11);
            	    lv_statement_6_0=ruleStatement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getEntryFuncRule());
            	      					}
            	      					add(
            	      						current,
            	      						"statement",
            	      						lv_statement_6_0,
            	      						"fr.istic.roboml.RoboML.Statement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

            otherlv_7=(Token)match(input,16,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_7, grammarAccess.getEntryFuncAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleEntryFunc"


    // $ANTLR start "entryRuleEString"
    // InternalRoboML.g:649:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalRoboML.g:649:47: (iv_ruleEString= ruleEString EOF )
            // InternalRoboML.g:650:2: iv_ruleEString= ruleEString EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEStringRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEString.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:656:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:662:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalRoboML.g:663:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalRoboML.g:663:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==RULE_STRING) ) {
                alt11=1;
            }
            else if ( (LA11_0==RULE_ID) ) {
                alt11=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalRoboML.g:664:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(this_STRING_0);
                      		
                    }
                    if ( state.backtracking==0 ) {

                      			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:672:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(this_ID_1);
                      		
                    }
                    if ( state.backtracking==0 ) {

                      			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleParameter"
    // InternalRoboML.g:683:1: entryRuleParameter returns [EObject current=null] : iv_ruleParameter= ruleParameter EOF ;
    public final EObject entryRuleParameter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParameter = null;


        try {
            // InternalRoboML.g:683:50: (iv_ruleParameter= ruleParameter EOF )
            // InternalRoboML.g:684:2: iv_ruleParameter= ruleParameter EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getParameterRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleParameter=ruleParameter();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleParameter; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:690:1: ruleParameter returns [EObject current=null] : ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) ) ;
    public final EObject ruleParameter() throws RecognitionException {
        EObject current = null;

        EObject lv_datatype_0_0 = null;

        AntlrDatatypeRuleToken lv_name_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:696:2: ( ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) ) )
            // InternalRoboML.g:697:2: ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) )
            {
            // InternalRoboML.g:697:2: ( ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) ) )
            // InternalRoboML.g:698:3: ( (lv_datatype_0_0= ruleDatatype ) ) ( (lv_name_1_0= ruleEString ) )
            {
            // InternalRoboML.g:698:3: ( (lv_datatype_0_0= ruleDatatype ) )
            // InternalRoboML.g:699:4: (lv_datatype_0_0= ruleDatatype )
            {
            // InternalRoboML.g:699:4: (lv_datatype_0_0= ruleDatatype )
            // InternalRoboML.g:700:5: lv_datatype_0_0= ruleDatatype
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getParameterAccess().getDatatypeDatatypeParserRuleCall_0_0());
              				
            }
            pushFollow(FOLLOW_6);
            lv_datatype_0_0=ruleDatatype();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            // InternalRoboML.g:717:3: ( (lv_name_1_0= ruleEString ) )
            // InternalRoboML.g:718:4: (lv_name_1_0= ruleEString )
            {
            // InternalRoboML.g:718:4: (lv_name_1_0= ruleEString )
            // InternalRoboML.g:719:5: lv_name_1_0= ruleEString
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getParameterAccess().getNameEStringParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_name_1_0=ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleParameter"


    // $ANTLR start "entryRuleNumberType"
    // InternalRoboML.g:740:1: entryRuleNumberType returns [EObject current=null] : iv_ruleNumberType= ruleNumberType EOF ;
    public final EObject entryRuleNumberType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNumberType = null;


        try {
            // InternalRoboML.g:740:51: (iv_ruleNumberType= ruleNumberType EOF )
            // InternalRoboML.g:741:2: iv_ruleNumberType= ruleNumberType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getNumberTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleNumberType=ruleNumberType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleNumberType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:747:1: ruleNumberType returns [EObject current=null] : ( () otherlv_1= 'number' ) ;
    public final EObject ruleNumberType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:753:2: ( ( () otherlv_1= 'number' ) )
            // InternalRoboML.g:754:2: ( () otherlv_1= 'number' )
            {
            // InternalRoboML.g:754:2: ( () otherlv_1= 'number' )
            // InternalRoboML.g:755:3: () otherlv_1= 'number'
            {
            // InternalRoboML.g:755:3: ()
            // InternalRoboML.g:756:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getNumberTypeAccess().getNumberTypeAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getNumberTypeAccess().getNumberKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleNumberType"


    // $ANTLR start "entryRuleBooleanType"
    // InternalRoboML.g:770:1: entryRuleBooleanType returns [EObject current=null] : iv_ruleBooleanType= ruleBooleanType EOF ;
    public final EObject entryRuleBooleanType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBooleanType = null;


        try {
            // InternalRoboML.g:770:52: (iv_ruleBooleanType= ruleBooleanType EOF )
            // InternalRoboML.g:771:2: iv_ruleBooleanType= ruleBooleanType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBooleanTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBooleanType=ruleBooleanType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBooleanType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:777:1: ruleBooleanType returns [EObject current=null] : ( () otherlv_1= 'boolean' ) ;
    public final EObject ruleBooleanType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:783:2: ( ( () otherlv_1= 'boolean' ) )
            // InternalRoboML.g:784:2: ( () otherlv_1= 'boolean' )
            {
            // InternalRoboML.g:784:2: ( () otherlv_1= 'boolean' )
            // InternalRoboML.g:785:3: () otherlv_1= 'boolean'
            {
            // InternalRoboML.g:785:3: ()
            // InternalRoboML.g:786:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getBooleanTypeAccess().getBooleanTypeAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,19,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getBooleanTypeAccess().getBooleanKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleBooleanType"


    // $ANTLR start "entryRuleReturn"
    // InternalRoboML.g:800:1: entryRuleReturn returns [EObject current=null] : iv_ruleReturn= ruleReturn EOF ;
    public final EObject entryRuleReturn() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReturn = null;


        try {
            // InternalRoboML.g:800:47: (iv_ruleReturn= ruleReturn EOF )
            // InternalRoboML.g:801:2: iv_ruleReturn= ruleReturn EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getReturnRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleReturn=ruleReturn();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleReturn; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:807:1: ruleReturn returns [EObject current=null] : ( () otherlv_1= 'Return' ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )? ) ;
    public final EObject ruleReturn() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject lv_expression_2_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:813:2: ( ( () otherlv_1= 'Return' ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )? ) )
            // InternalRoboML.g:814:2: ( () otherlv_1= 'Return' ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )? )
            {
            // InternalRoboML.g:814:2: ( () otherlv_1= 'Return' ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )? )
            // InternalRoboML.g:815:3: () otherlv_1= 'Return' ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )?
            {
            // InternalRoboML.g:815:3: ()
            // InternalRoboML.g:816:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getReturnAccess().getReturnAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,20,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getReturnAccess().getReturnKeyword_1());
              		
            }
            // InternalRoboML.g:826:3: ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )?
            int alt12=2;
            alt12 = dfa12.predict(input);
            switch (alt12) {
                case 1 :
                    // InternalRoboML.g:827:4: ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression )
                    {
                    // InternalRoboML.g:831:4: (lv_expression_2_0= ruleExpression )
                    // InternalRoboML.g:832:5: lv_expression_2_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getReturnAccess().getExpressionExpressionParserRuleCall_2_0());
                      				
                    }
                    pushFollow(FOLLOW_2);
                    lv_expression_2_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getReturnRule());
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
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleReturn"


    // $ANTLR start "entryRuleVarDecl"
    // InternalRoboML.g:853:1: entryRuleVarDecl returns [EObject current=null] : iv_ruleVarDecl= ruleVarDecl EOF ;
    public final EObject entryRuleVarDecl() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarDecl = null;


        try {
            // InternalRoboML.g:853:48: (iv_ruleVarDecl= ruleVarDecl EOF )
            // InternalRoboML.g:854:2: iv_ruleVarDecl= ruleVarDecl EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getVarDeclRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleVarDecl=ruleVarDecl();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleVarDecl; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:860:1: ruleVarDecl returns [EObject current=null] : (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? ) ;
    public final EObject ruleVarDecl() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        EObject lv_datatype_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_expression_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:866:2: ( (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? ) )
            // InternalRoboML.g:867:2: (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? )
            {
            // InternalRoboML.g:867:2: (otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )? )
            // InternalRoboML.g:868:3: otherlv_0= 'var' ( (lv_datatype_1_0= ruleDatatype ) ) ( (lv_name_2_0= ruleEString ) ) (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )?
            {
            otherlv_0=(Token)match(input,21,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getVarDeclAccess().getVarKeyword_0());
              		
            }
            // InternalRoboML.g:872:3: ( (lv_datatype_1_0= ruleDatatype ) )
            // InternalRoboML.g:873:4: (lv_datatype_1_0= ruleDatatype )
            {
            // InternalRoboML.g:873:4: (lv_datatype_1_0= ruleDatatype )
            // InternalRoboML.g:874:5: lv_datatype_1_0= ruleDatatype
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getVarDeclAccess().getDatatypeDatatypeParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_6);
            lv_datatype_1_0=ruleDatatype();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            // InternalRoboML.g:891:3: ( (lv_name_2_0= ruleEString ) )
            // InternalRoboML.g:892:4: (lv_name_2_0= ruleEString )
            {
            // InternalRoboML.g:892:4: (lv_name_2_0= ruleEString )
            // InternalRoboML.g:893:5: lv_name_2_0= ruleEString
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getVarDeclAccess().getNameEStringParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_16);
            lv_name_2_0=ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            // InternalRoboML.g:910:3: (otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==22) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalRoboML.g:911:4: otherlv_3= '=' ( (lv_expression_4_0= ruleExpression ) )
                    {
                    otherlv_3=(Token)match(input,22,FOLLOW_17); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getVarDeclAccess().getEqualsSignKeyword_3_0());
                      			
                    }
                    // InternalRoboML.g:915:4: ( (lv_expression_4_0= ruleExpression ) )
                    // InternalRoboML.g:916:5: (lv_expression_4_0= ruleExpression )
                    {
                    // InternalRoboML.g:916:5: (lv_expression_4_0= ruleExpression )
                    // InternalRoboML.g:917:6: lv_expression_4_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getVarDeclAccess().getExpressionExpressionParserRuleCall_3_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_expression_4_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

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


                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleVarDecl"


    // $ANTLR start "entryRuleVarAssign"
    // InternalRoboML.g:939:1: entryRuleVarAssign returns [EObject current=null] : iv_ruleVarAssign= ruleVarAssign EOF ;
    public final EObject entryRuleVarAssign() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarAssign = null;


        try {
            // InternalRoboML.g:939:50: (iv_ruleVarAssign= ruleVarAssign EOF )
            // InternalRoboML.g:940:2: iv_ruleVarAssign= ruleVarAssign EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getVarAssignRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleVarAssign=ruleVarAssign();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleVarAssign; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:946:1: ruleVarAssign returns [EObject current=null] : ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) ) ;
    public final EObject ruleVarAssign() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject lv_varCallExpr_0_0 = null;

        EObject lv_expression_2_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:952:2: ( ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) ) )
            // InternalRoboML.g:953:2: ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:953:2: ( ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) )
            // InternalRoboML.g:954:3: ( (lv_varCallExpr_0_0= ruleVarCallExpr ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) )
            {
            // InternalRoboML.g:954:3: ( (lv_varCallExpr_0_0= ruleVarCallExpr ) )
            // InternalRoboML.g:955:4: (lv_varCallExpr_0_0= ruleVarCallExpr )
            {
            // InternalRoboML.g:955:4: (lv_varCallExpr_0_0= ruleVarCallExpr )
            // InternalRoboML.g:956:5: lv_varCallExpr_0_0= ruleVarCallExpr
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getVarAssignAccess().getVarCallExprVarCallExprParserRuleCall_0_0());
              				
            }
            pushFollow(FOLLOW_18);
            lv_varCallExpr_0_0=ruleVarCallExpr();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_1=(Token)match(input,22,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getVarAssignAccess().getEqualsSignKeyword_1());
              		
            }
            // InternalRoboML.g:977:3: ( (lv_expression_2_0= ruleExpression ) )
            // InternalRoboML.g:978:4: (lv_expression_2_0= ruleExpression )
            {
            // InternalRoboML.g:978:4: (lv_expression_2_0= ruleExpression )
            // InternalRoboML.g:979:5: lv_expression_2_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getVarAssignAccess().getExpressionExpressionParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression_2_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleVarAssign"


    // $ANTLR start "entryRuleIf"
    // InternalRoboML.g:1000:1: entryRuleIf returns [EObject current=null] : iv_ruleIf= ruleIf EOF ;
    public final EObject entryRuleIf() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIf = null;


        try {
            // InternalRoboML.g:1000:43: (iv_ruleIf= ruleIf EOF )
            // InternalRoboML.g:1001:2: iv_ruleIf= ruleIf EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getIfRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleIf=ruleIf();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleIf; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1007:1: ruleIf returns [EObject current=null] : (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) )* otherlv_4= '}' (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )? ) ;
    public final EObject ruleIf() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        EObject lv_expression_1_0 = null;

        EObject lv_thenBody_3_0 = null;

        EObject lv_elseBody_7_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1013:2: ( (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) )* otherlv_4= '}' (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )? ) )
            // InternalRoboML.g:1014:2: (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) )* otherlv_4= '}' (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )? )
            {
            // InternalRoboML.g:1014:2: (otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) )* otherlv_4= '}' (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )? )
            // InternalRoboML.g:1015:3: otherlv_0= 'If' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_thenBody_3_0= ruleStatement ) )* otherlv_4= '}' (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )?
            {
            otherlv_0=(Token)match(input,23,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getIfAccess().getIfKeyword_0());
              		
            }
            // InternalRoboML.g:1019:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1020:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1020:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1021:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getIfAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_10);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,15,FOLLOW_11); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getIfAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalRoboML.g:1042:3: ( (lv_thenBody_3_0= ruleStatement ) )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( ((LA14_0>=RULE_STRING && LA14_0<=RULE_ID)||(LA14_0>=20 && LA14_0<=21)||LA14_0==23||(LA14_0>=25 && LA14_0<=26)||(LA14_0>=28 && LA14_0<=33)) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalRoboML.g:1043:4: (lv_thenBody_3_0= ruleStatement )
            	    {
            	    // InternalRoboML.g:1043:4: (lv_thenBody_3_0= ruleStatement )
            	    // InternalRoboML.g:1044:5: lv_thenBody_3_0= ruleStatement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getIfAccess().getThenBodyStatementParserRuleCall_3_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_11);
            	    lv_thenBody_3_0=ruleStatement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

            otherlv_4=(Token)match(input,16,FOLLOW_19); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getIfAccess().getRightCurlyBracketKeyword_4());
              		
            }
            // InternalRoboML.g:1065:3: (otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}' )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==24) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalRoboML.g:1066:4: otherlv_5= 'Else' otherlv_6= '{' ( (lv_elseBody_7_0= ruleStatement ) )* otherlv_8= '}'
                    {
                    otherlv_5=(Token)match(input,24,FOLLOW_10); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getIfAccess().getElseKeyword_5_0());
                      			
                    }
                    otherlv_6=(Token)match(input,15,FOLLOW_11); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_6, grammarAccess.getIfAccess().getLeftCurlyBracketKeyword_5_1());
                      			
                    }
                    // InternalRoboML.g:1074:4: ( (lv_elseBody_7_0= ruleStatement ) )*
                    loop15:
                    do {
                        int alt15=2;
                        int LA15_0 = input.LA(1);

                        if ( ((LA15_0>=RULE_STRING && LA15_0<=RULE_ID)||(LA15_0>=20 && LA15_0<=21)||LA15_0==23||(LA15_0>=25 && LA15_0<=26)||(LA15_0>=28 && LA15_0<=33)) ) {
                            alt15=1;
                        }


                        switch (alt15) {
                    	case 1 :
                    	    // InternalRoboML.g:1075:5: (lv_elseBody_7_0= ruleStatement )
                    	    {
                    	    // InternalRoboML.g:1075:5: (lv_elseBody_7_0= ruleStatement )
                    	    // InternalRoboML.g:1076:6: lv_elseBody_7_0= ruleStatement
                    	    {
                    	    if ( state.backtracking==0 ) {

                    	      						newCompositeNode(grammarAccess.getIfAccess().getElseBodyStatementParserRuleCall_5_2_0());
                    	      					
                    	    }
                    	    pushFollow(FOLLOW_11);
                    	    lv_elseBody_7_0=ruleStatement();

                    	    state._fsp--;
                    	    if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      						if (current==null) {
                    	      							current = createModelElementForParent(grammarAccess.getIfRule());
                    	      						}
                    	      						add(
                    	      							current,
                    	      							"elseBody",
                    	      							lv_elseBody_7_0,
                    	      							"fr.istic.roboml.RoboML.Statement");
                    	      						afterParserOrEnumRuleCall();
                    	      					
                    	    }

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop15;
                        }
                    } while (true);

                    otherlv_8=(Token)match(input,16,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_8, grammarAccess.getIfAccess().getRightCurlyBracketKeyword_5_3());
                      			
                    }

                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleIf"


    // $ANTLR start "entryRuleLoop"
    // InternalRoboML.g:1102:1: entryRuleLoop returns [EObject current=null] : iv_ruleLoop= ruleLoop EOF ;
    public final EObject entryRuleLoop() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLoop = null;


        try {
            // InternalRoboML.g:1102:45: (iv_ruleLoop= ruleLoop EOF )
            // InternalRoboML.g:1103:2: iv_ruleLoop= ruleLoop EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLoopRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLoop=ruleLoop();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLoop; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1109:1: ruleLoop returns [EObject current=null] : (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_body_3_0= ruleStatement ) )* otherlv_4= '}' ) ;
    public final EObject ruleLoop() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_expression_1_0 = null;

        EObject lv_body_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1115:2: ( (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_body_3_0= ruleStatement ) )* otherlv_4= '}' ) )
            // InternalRoboML.g:1116:2: (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_body_3_0= ruleStatement ) )* otherlv_4= '}' )
            {
            // InternalRoboML.g:1116:2: (otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_body_3_0= ruleStatement ) )* otherlv_4= '}' )
            // InternalRoboML.g:1117:3: otherlv_0= 'Loop' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= '{' ( (lv_body_3_0= ruleStatement ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,25,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getLoopAccess().getLoopKeyword_0());
              		
            }
            // InternalRoboML.g:1121:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1122:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1122:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1123:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLoopAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_10);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,15,FOLLOW_11); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getLoopAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalRoboML.g:1144:3: ( (lv_body_3_0= ruleStatement ) )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( ((LA17_0>=RULE_STRING && LA17_0<=RULE_ID)||(LA17_0>=20 && LA17_0<=21)||LA17_0==23||(LA17_0>=25 && LA17_0<=26)||(LA17_0>=28 && LA17_0<=33)) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalRoboML.g:1145:4: (lv_body_3_0= ruleStatement )
            	    {
            	    // InternalRoboML.g:1145:4: (lv_body_3_0= ruleStatement )
            	    // InternalRoboML.g:1146:5: lv_body_3_0= ruleStatement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getLoopAccess().getBodyStatementParserRuleCall_3_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_11);
            	    lv_body_3_0=ruleStatement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

            otherlv_4=(Token)match(input,16,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getLoopAccess().getRightCurlyBracketKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleLoop"


    // $ANTLR start "entryRuleSpeedSetter"
    // InternalRoboML.g:1171:1: entryRuleSpeedSetter returns [EObject current=null] : iv_ruleSpeedSetter= ruleSpeedSetter EOF ;
    public final EObject entryRuleSpeedSetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSpeedSetter = null;


        try {
            // InternalRoboML.g:1171:52: (iv_ruleSpeedSetter= ruleSpeedSetter EOF )
            // InternalRoboML.g:1172:2: iv_ruleSpeedSetter= ruleSpeedSetter EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSpeedSetterRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSpeedSetter=ruleSpeedSetter();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSpeedSetter; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1178:1: ruleSpeedSetter returns [EObject current=null] : (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' ) ;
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
            // InternalRoboML.g:1184:2: ( (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' ) )
            // InternalRoboML.g:1185:2: (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' )
            {
            // InternalRoboML.g:1185:2: (otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')' )
            // InternalRoboML.g:1186:3: otherlv_0= 'setSpeed' otherlv_1= '(' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSpeedSetterAccess().getSetSpeedKeyword_0());
              		
            }
            otherlv_1=(Token)match(input,12,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getSpeedSetterAccess().getLeftParenthesisKeyword_1());
              		
            }
            // InternalRoboML.g:1194:3: ( (lv_expression_2_0= ruleExpression ) )
            // InternalRoboML.g:1195:4: (lv_expression_2_0= ruleExpression )
            {
            // InternalRoboML.g:1195:4: (lv_expression_2_0= ruleExpression )
            // InternalRoboML.g:1196:5: lv_expression_2_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getSpeedSetterAccess().getExpressionExpressionParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_20);
            lv_expression_2_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_3=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getSpeedSetterAccess().getInKeyword_3());
              		
            }
            // InternalRoboML.g:1217:3: ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1218:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1218:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            // InternalRoboML.g:1219:5: lv_distanceUnit_4_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getSpeedSetterAccess().getDistanceUnitDistanceUnitParserRuleCall_4_0());
              				
            }
            pushFollow(FOLLOW_14);
            lv_distanceUnit_4_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_5=(Token)match(input,14,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getSpeedSetterAccess().getRightParenthesisKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleSpeedSetter"


    // $ANTLR start "entryRuleUnclock"
    // InternalRoboML.g:1244:1: entryRuleUnclock returns [EObject current=null] : iv_ruleUnclock= ruleUnclock EOF ;
    public final EObject entryRuleUnclock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUnclock = null;


        try {
            // InternalRoboML.g:1244:48: (iv_ruleUnclock= ruleUnclock EOF )
            // InternalRoboML.g:1245:2: iv_ruleUnclock= ruleUnclock EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUnclockRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUnclock=ruleUnclock();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUnclock; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1251:1: ruleUnclock returns [EObject current=null] : (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleUnclock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1257:2: ( (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalRoboML.g:1258:2: (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:1258:2: (otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalRoboML.g:1259:3: otherlv_0= 'Unclock' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,28,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getUnclockAccess().getUnclockKeyword_0());
              		
            }
            // InternalRoboML.g:1263:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1264:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1264:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1265:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUnclockAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleUnclock"


    // $ANTLR start "entryRuleClock"
    // InternalRoboML.g:1286:1: entryRuleClock returns [EObject current=null] : iv_ruleClock= ruleClock EOF ;
    public final EObject entryRuleClock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClock = null;


        try {
            // InternalRoboML.g:1286:46: (iv_ruleClock= ruleClock EOF )
            // InternalRoboML.g:1287:2: iv_ruleClock= ruleClock EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getClockRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleClock=ruleClock();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleClock; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1293:1: ruleClock returns [EObject current=null] : (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleClock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1299:2: ( (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalRoboML.g:1300:2: (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalRoboML.g:1300:2: (otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalRoboML.g:1301:3: otherlv_0= 'Clock' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,29,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getClockAccess().getClockKeyword_0());
              		
            }
            // InternalRoboML.g:1305:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1306:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1306:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1307:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getClockAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleClock"


    // $ANTLR start "entryRuleRight"
    // InternalRoboML.g:1328:1: entryRuleRight returns [EObject current=null] : iv_ruleRight= ruleRight EOF ;
    public final EObject entryRuleRight() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRight = null;


        try {
            // InternalRoboML.g:1328:46: (iv_ruleRight= ruleRight EOF )
            // InternalRoboML.g:1329:2: iv_ruleRight= ruleRight EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getRightRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleRight=ruleRight();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleRight; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1335:1: ruleRight returns [EObject current=null] : (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleRight() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1341:2: ( (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1342:2: (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1342:2: (otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1343:3: otherlv_0= 'Right' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,30,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getRightAccess().getRightKeyword_0());
              		
            }
            // InternalRoboML.g:1347:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1348:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1348:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1349:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getRightAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getRightAccess().getInKeyword_2());
              		
            }
            // InternalRoboML.g:1370:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1371:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1371:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1372:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getRightAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleRight"


    // $ANTLR start "entryRuleLeft"
    // InternalRoboML.g:1393:1: entryRuleLeft returns [EObject current=null] : iv_ruleLeft= ruleLeft EOF ;
    public final EObject entryRuleLeft() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLeft = null;


        try {
            // InternalRoboML.g:1393:45: (iv_ruleLeft= ruleLeft EOF )
            // InternalRoboML.g:1394:2: iv_ruleLeft= ruleLeft EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLeftRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLeft=ruleLeft();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLeft; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1400:1: ruleLeft returns [EObject current=null] : (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleLeft() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1406:2: ( (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1407:2: (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1407:2: (otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1408:3: otherlv_0= 'Left' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,31,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getLeftAccess().getLeftKeyword_0());
              		
            }
            // InternalRoboML.g:1412:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1413:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1413:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1414:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLeftAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getLeftAccess().getInKeyword_2());
              		
            }
            // InternalRoboML.g:1435:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1436:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1436:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1437:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLeftAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleLeft"


    // $ANTLR start "entryRuleForward"
    // InternalRoboML.g:1458:1: entryRuleForward returns [EObject current=null] : iv_ruleForward= ruleForward EOF ;
    public final EObject entryRuleForward() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleForward = null;


        try {
            // InternalRoboML.g:1458:48: (iv_ruleForward= ruleForward EOF )
            // InternalRoboML.g:1459:2: iv_ruleForward= ruleForward EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getForwardRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleForward=ruleForward();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleForward; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1465:1: ruleForward returns [EObject current=null] : (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleForward() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1471:2: ( (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1472:2: (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1472:2: (otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1473:3: otherlv_0= 'Forward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,32,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getForwardAccess().getForwardKeyword_0());
              		
            }
            // InternalRoboML.g:1477:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1478:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1478:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1479:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getForwardAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getForwardAccess().getInKeyword_2());
              		
            }
            // InternalRoboML.g:1500:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1501:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1501:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1502:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getForwardAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleForward"


    // $ANTLR start "entryRuleBackward"
    // InternalRoboML.g:1523:1: entryRuleBackward returns [EObject current=null] : iv_ruleBackward= ruleBackward EOF ;
    public final EObject entryRuleBackward() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBackward = null;


        try {
            // InternalRoboML.g:1523:49: (iv_ruleBackward= ruleBackward EOF )
            // InternalRoboML.g:1524:2: iv_ruleBackward= ruleBackward EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBackwardRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBackward=ruleBackward();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBackward; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1530:1: ruleBackward returns [EObject current=null] : (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleBackward() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;

        EObject lv_distanceUnit_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1536:2: ( (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:1537:2: (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:1537:2: (otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:1538:3: otherlv_0= 'Backward' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'in' ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,33,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBackwardAccess().getBackwardKeyword_0());
              		
            }
            // InternalRoboML.g:1542:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalRoboML.g:1543:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalRoboML.g:1543:4: (lv_expression_1_0= ruleExpression )
            // InternalRoboML.g:1544:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBackwardAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_20);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            otherlv_2=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBackwardAccess().getInKeyword_2());
              		
            }
            // InternalRoboML.g:1565:3: ( (lv_distanceUnit_3_0= ruleDistanceUnit ) )
            // InternalRoboML.g:1566:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:1566:4: (lv_distanceUnit_3_0= ruleDistanceUnit )
            // InternalRoboML.g:1567:5: lv_distanceUnit_3_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBackwardAccess().getDistanceUnitDistanceUnitParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_distanceUnit_3_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleBackward"


    // $ANTLR start "entryRuleCallStmt"
    // InternalRoboML.g:1588:1: entryRuleCallStmt returns [EObject current=null] : iv_ruleCallStmt= ruleCallStmt EOF ;
    public final EObject entryRuleCallStmt() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCallStmt = null;


        try {
            // InternalRoboML.g:1588:49: (iv_ruleCallStmt= ruleCallStmt EOF )
            // InternalRoboML.g:1589:2: iv_ruleCallStmt= ruleCallStmt EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getCallStmtRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleCallStmt=ruleCallStmt();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleCallStmt; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1595:1: ruleCallStmt returns [EObject current=null] : ( (lv_funcCall_0_0= ruleFuncCall ) ) ;
    public final EObject ruleCallStmt() throws RecognitionException {
        EObject current = null;

        EObject lv_funcCall_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1601:2: ( ( (lv_funcCall_0_0= ruleFuncCall ) ) )
            // InternalRoboML.g:1602:2: ( (lv_funcCall_0_0= ruleFuncCall ) )
            {
            // InternalRoboML.g:1602:2: ( (lv_funcCall_0_0= ruleFuncCall ) )
            // InternalRoboML.g:1603:3: (lv_funcCall_0_0= ruleFuncCall )
            {
            // InternalRoboML.g:1603:3: (lv_funcCall_0_0= ruleFuncCall )
            // InternalRoboML.g:1604:4: lv_funcCall_0_0= ruleFuncCall
            {
            if ( state.backtracking==0 ) {

              				newCompositeNode(grammarAccess.getCallStmtAccess().getFuncCallFuncCallParserRuleCall_0());
              			
            }
            pushFollow(FOLLOW_2);
            lv_funcCall_0_0=ruleFuncCall();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleCallStmt"


    // $ANTLR start "entryRuleFuncCall"
    // InternalRoboML.g:1624:1: entryRuleFuncCall returns [EObject current=null] : iv_ruleFuncCall= ruleFuncCall EOF ;
    public final EObject entryRuleFuncCall() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFuncCall = null;


        try {
            // InternalRoboML.g:1624:49: (iv_ruleFuncCall= ruleFuncCall EOF )
            // InternalRoboML.g:1625:2: iv_ruleFuncCall= ruleFuncCall EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getFuncCallRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleFuncCall=ruleFuncCall();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleFuncCall; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1631:1: ruleFuncCall returns [EObject current=null] : ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) ;
    public final EObject ruleFuncCall() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_params_2_0 = null;

        EObject lv_params_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1637:2: ( ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) )
            // InternalRoboML.g:1638:2: ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            {
            // InternalRoboML.g:1638:2: ( ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            // InternalRoboML.g:1639:3: ( ( ruleEString ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')'
            {
            // InternalRoboML.g:1639:3: ( ( ruleEString ) )
            // InternalRoboML.g:1640:4: ( ruleEString )
            {
            // InternalRoboML.g:1640:4: ( ruleEString )
            // InternalRoboML.g:1641:5: ruleEString
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getFuncCallRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getFuncCallAccess().getFunctionFuncCrossReference_0_0());
              				
            }
            pushFollow(FOLLOW_7);
            ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_1=(Token)match(input,12,FOLLOW_22); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getFuncCallAccess().getLeftParenthesisKeyword_1());
              		
            }
            // InternalRoboML.g:1659:3: ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( ((LA19_0>=RULE_STRING && LA19_0<=RULE_INT)||LA19_0==12||LA19_0==41||(LA19_0>=44 && LA19_0<=47)) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalRoboML.g:1660:4: ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    {
                    // InternalRoboML.g:1660:4: ( (lv_params_2_0= ruleExpression ) )
                    // InternalRoboML.g:1661:5: (lv_params_2_0= ruleExpression )
                    {
                    // InternalRoboML.g:1661:5: (lv_params_2_0= ruleExpression )
                    // InternalRoboML.g:1662:6: lv_params_2_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFuncCallAccess().getParamsExpressionParserRuleCall_2_0_0());
                      					
                    }
                    pushFollow(FOLLOW_9);
                    lv_params_2_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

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


                    }

                    // InternalRoboML.g:1679:4: (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    loop18:
                    do {
                        int alt18=2;
                        int LA18_0 = input.LA(1);

                        if ( (LA18_0==13) ) {
                            alt18=1;
                        }


                        switch (alt18) {
                    	case 1 :
                    	    // InternalRoboML.g:1680:5: otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) )
                    	    {
                    	    otherlv_3=(Token)match(input,13,FOLLOW_17); if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      					newLeafNode(otherlv_3, grammarAccess.getFuncCallAccess().getCommaKeyword_2_1_0());
                    	      				
                    	    }
                    	    // InternalRoboML.g:1684:5: ( (lv_params_4_0= ruleExpression ) )
                    	    // InternalRoboML.g:1685:6: (lv_params_4_0= ruleExpression )
                    	    {
                    	    // InternalRoboML.g:1685:6: (lv_params_4_0= ruleExpression )
                    	    // InternalRoboML.g:1686:7: lv_params_4_0= ruleExpression
                    	    {
                    	    if ( state.backtracking==0 ) {

                    	      							newCompositeNode(grammarAccess.getFuncCallAccess().getParamsExpressionParserRuleCall_2_1_1_0());
                    	      						
                    	    }
                    	    pushFollow(FOLLOW_9);
                    	    lv_params_4_0=ruleExpression();

                    	    state._fsp--;
                    	    if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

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


                    	    }
                    	    break;

                    	default :
                    	    break loop18;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_5=(Token)match(input,14,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getFuncCallAccess().getRightParenthesisKeyword_3());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleFuncCall"


    // $ANTLR start "entryRuleVarCallExpr"
    // InternalRoboML.g:1713:1: entryRuleVarCallExpr returns [EObject current=null] : iv_ruleVarCallExpr= ruleVarCallExpr EOF ;
    public final EObject entryRuleVarCallExpr() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVarCallExpr = null;


        try {
            // InternalRoboML.g:1713:52: (iv_ruleVarCallExpr= ruleVarCallExpr EOF )
            // InternalRoboML.g:1714:2: iv_ruleVarCallExpr= ruleVarCallExpr EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getVarCallExprRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleVarCallExpr=ruleVarCallExpr();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleVarCallExpr; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1720:1: ruleVarCallExpr returns [EObject current=null] : ( ( ruleEString ) ) ;
    public final EObject ruleVarCallExpr() throws RecognitionException {
        EObject current = null;


        	enterRule();

        try {
            // InternalRoboML.g:1726:2: ( ( ( ruleEString ) ) )
            // InternalRoboML.g:1727:2: ( ( ruleEString ) )
            {
            // InternalRoboML.g:1727:2: ( ( ruleEString ) )
            // InternalRoboML.g:1728:3: ( ruleEString )
            {
            // InternalRoboML.g:1728:3: ( ruleEString )
            // InternalRoboML.g:1729:4: ruleEString
            {
            if ( state.backtracking==0 ) {

              				if (current==null) {
              					current = createModelElement(grammarAccess.getVarCallExprRule());
              				}
              			
            }
            if ( state.backtracking==0 ) {

              				newCompositeNode(grammarAccess.getVarCallExprAccess().getDeclarationDeclarationCrossReference_0());
              			
            }
            pushFollow(FOLLOW_2);
            ruleEString();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				afterParserOrEnumRuleCall();
              			
            }

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleVarCallExpr"


    // $ANTLR start "entryRuleOrExpression"
    // InternalRoboML.g:1746:1: entryRuleOrExpression returns [EObject current=null] : iv_ruleOrExpression= ruleOrExpression EOF ;
    public final EObject entryRuleOrExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOrExpression = null;


        try {
            // InternalRoboML.g:1746:53: (iv_ruleOrExpression= ruleOrExpression EOF )
            // InternalRoboML.g:1747:2: iv_ruleOrExpression= ruleOrExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getOrExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleOrExpression=ruleOrExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleOrExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1753:1: ruleOrExpression returns [EObject current=null] : (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* ) ;
    public final EObject ruleOrExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_AndExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1759:2: ( (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* ) )
            // InternalRoboML.g:1760:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* )
            {
            // InternalRoboML.g:1760:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )* )
            // InternalRoboML.g:1761:3: this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getOrExpressionAccess().getAndExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_23);
            this_AndExpression_0=ruleAndExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_AndExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:1769:3: ( () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) ) )*
            loop20:
            do {
                int alt20=2;
                int LA20_0 = input.LA(1);

                if ( (LA20_0==34) ) {
                    alt20=1;
                }


                switch (alt20) {
            	case 1 :
            	    // InternalRoboML.g:1770:4: () otherlv_2= 'or' ( (lv_rightExpr_3_0= ruleAndExpression ) )
            	    {
            	    // InternalRoboML.g:1770:4: ()
            	    // InternalRoboML.g:1771:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getOrExpressionAccess().getOrOpLeftExprAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    otherlv_2=(Token)match(input,34,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				newLeafNode(otherlv_2, grammarAccess.getOrExpressionAccess().getOrKeyword_1_1());
            	      			
            	    }
            	    // InternalRoboML.g:1781:4: ( (lv_rightExpr_3_0= ruleAndExpression ) )
            	    // InternalRoboML.g:1782:5: (lv_rightExpr_3_0= ruleAndExpression )
            	    {
            	    // InternalRoboML.g:1782:5: (lv_rightExpr_3_0= ruleAndExpression )
            	    // InternalRoboML.g:1783:6: lv_rightExpr_3_0= ruleAndExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getOrExpressionAccess().getRightExprAndExpressionParserRuleCall_1_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_23);
            	    lv_rightExpr_3_0=ruleAndExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop20;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleOrExpression"


    // $ANTLR start "entryRuleAndExpression"
    // InternalRoboML.g:1805:1: entryRuleAndExpression returns [EObject current=null] : iv_ruleAndExpression= ruleAndExpression EOF ;
    public final EObject entryRuleAndExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAndExpression = null;


        try {
            // InternalRoboML.g:1805:54: (iv_ruleAndExpression= ruleAndExpression EOF )
            // InternalRoboML.g:1806:2: iv_ruleAndExpression= ruleAndExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getAndExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleAndExpression=ruleAndExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleAndExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1812:1: ruleAndExpression returns [EObject current=null] : (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* ) ;
    public final EObject ruleAndExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_EqualityExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1818:2: ( (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* ) )
            // InternalRoboML.g:1819:2: (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* )
            {
            // InternalRoboML.g:1819:2: (this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )* )
            // InternalRoboML.g:1820:3: this_EqualityExpression_0= ruleEqualityExpression ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getAndExpressionAccess().getEqualityExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_24);
            this_EqualityExpression_0=ruleEqualityExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_EqualityExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:1828:3: ( () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) ) )*
            loop21:
            do {
                int alt21=2;
                int LA21_0 = input.LA(1);

                if ( (LA21_0==35) ) {
                    alt21=1;
                }


                switch (alt21) {
            	case 1 :
            	    // InternalRoboML.g:1829:4: () otherlv_2= 'and' ( (lv_rightExpr_3_0= ruleEqualityExpression ) )
            	    {
            	    // InternalRoboML.g:1829:4: ()
            	    // InternalRoboML.g:1830:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getAndExpressionAccess().getAndOpLeftExprAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    otherlv_2=(Token)match(input,35,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				newLeafNode(otherlv_2, grammarAccess.getAndExpressionAccess().getAndKeyword_1_1());
            	      			
            	    }
            	    // InternalRoboML.g:1840:4: ( (lv_rightExpr_3_0= ruleEqualityExpression ) )
            	    // InternalRoboML.g:1841:5: (lv_rightExpr_3_0= ruleEqualityExpression )
            	    {
            	    // InternalRoboML.g:1841:5: (lv_rightExpr_3_0= ruleEqualityExpression )
            	    // InternalRoboML.g:1842:6: lv_rightExpr_3_0= ruleEqualityExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getAndExpressionAccess().getRightExprEqualityExpressionParserRuleCall_1_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_24);
            	    lv_rightExpr_3_0=ruleEqualityExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop21;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleAndExpression"


    // $ANTLR start "entryRuleEqualityExpression"
    // InternalRoboML.g:1864:1: entryRuleEqualityExpression returns [EObject current=null] : iv_ruleEqualityExpression= ruleEqualityExpression EOF ;
    public final EObject entryRuleEqualityExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEqualityExpression = null;


        try {
            // InternalRoboML.g:1864:59: (iv_ruleEqualityExpression= ruleEqualityExpression EOF )
            // InternalRoboML.g:1865:2: iv_ruleEqualityExpression= ruleEqualityExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEqualityExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEqualityExpression=ruleEqualityExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEqualityExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1871:1: ruleEqualityExpression returns [EObject current=null] : (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* ) ;
    public final EObject ruleEqualityExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_ComparisonExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1877:2: ( (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* ) )
            // InternalRoboML.g:1878:2: (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* )
            {
            // InternalRoboML.g:1878:2: (this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )* )
            // InternalRoboML.g:1879:3: this_ComparisonExpression_0= ruleComparisonExpression ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getEqualityExpressionAccess().getComparisonExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_25);
            this_ComparisonExpression_0=ruleComparisonExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_ComparisonExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:1887:3: ( ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) ) | ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) ) )*
            loop22:
            do {
                int alt22=3;
                int LA22_0 = input.LA(1);

                if ( (LA22_0==36) ) {
                    alt22=1;
                }
                else if ( (LA22_0==37) ) {
                    alt22=2;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalRoboML.g:1888:4: ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) )
            	    {
            	    // InternalRoboML.g:1888:4: ( () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) ) )
            	    // InternalRoboML.g:1889:5: () otherlv_2= '==' ( (lv_rightExpr_3_0= ruleComparisonExpression ) )
            	    {
            	    // InternalRoboML.g:1889:5: ()
            	    // InternalRoboML.g:1890:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getEqualityExpressionAccess().getEqualOpLeftExprAction_1_0_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_2=(Token)match(input,36,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_2, grammarAccess.getEqualityExpressionAccess().getEqualsSignEqualsSignKeyword_1_0_1());
            	      				
            	    }
            	    // InternalRoboML.g:1900:5: ( (lv_rightExpr_3_0= ruleComparisonExpression ) )
            	    // InternalRoboML.g:1901:6: (lv_rightExpr_3_0= ruleComparisonExpression )
            	    {
            	    // InternalRoboML.g:1901:6: (lv_rightExpr_3_0= ruleComparisonExpression )
            	    // InternalRoboML.g:1902:7: lv_rightExpr_3_0= ruleComparisonExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getEqualityExpressionAccess().getRightExprComparisonExpressionParserRuleCall_1_0_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_25);
            	    lv_rightExpr_3_0=ruleComparisonExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:1921:4: ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) )
            	    {
            	    // InternalRoboML.g:1921:4: ( () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) ) )
            	    // InternalRoboML.g:1922:5: () otherlv_5= '!=' ( (lv_rightExpr_6_0= ruleComparisonExpression ) )
            	    {
            	    // InternalRoboML.g:1922:5: ()
            	    // InternalRoboML.g:1923:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getEqualityExpressionAccess().getDiffOpLeftExprAction_1_1_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_5=(Token)match(input,37,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_5, grammarAccess.getEqualityExpressionAccess().getExclamationMarkEqualsSignKeyword_1_1_1());
            	      				
            	    }
            	    // InternalRoboML.g:1933:5: ( (lv_rightExpr_6_0= ruleComparisonExpression ) )
            	    // InternalRoboML.g:1934:6: (lv_rightExpr_6_0= ruleComparisonExpression )
            	    {
            	    // InternalRoboML.g:1934:6: (lv_rightExpr_6_0= ruleComparisonExpression )
            	    // InternalRoboML.g:1935:7: lv_rightExpr_6_0= ruleComparisonExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getEqualityExpressionAccess().getRightExprComparisonExpressionParserRuleCall_1_1_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_25);
            	    lv_rightExpr_6_0=ruleComparisonExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleEqualityExpression"


    // $ANTLR start "entryRuleComparisonExpression"
    // InternalRoboML.g:1958:1: entryRuleComparisonExpression returns [EObject current=null] : iv_ruleComparisonExpression= ruleComparisonExpression EOF ;
    public final EObject entryRuleComparisonExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparisonExpression = null;


        try {
            // InternalRoboML.g:1958:61: (iv_ruleComparisonExpression= ruleComparisonExpression EOF )
            // InternalRoboML.g:1959:2: iv_ruleComparisonExpression= ruleComparisonExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getComparisonExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleComparisonExpression=ruleComparisonExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleComparisonExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:1965:1: ruleComparisonExpression returns [EObject current=null] : (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* ) ;
    public final EObject ruleComparisonExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_AdditiveExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:1971:2: ( (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* ) )
            // InternalRoboML.g:1972:2: (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* )
            {
            // InternalRoboML.g:1972:2: (this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )* )
            // InternalRoboML.g:1973:3: this_AdditiveExpression_0= ruleAdditiveExpression ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getComparisonExpressionAccess().getAdditiveExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_26);
            this_AdditiveExpression_0=ruleAdditiveExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_AdditiveExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:1981:3: ( ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) ) | ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) ) )*
            loop23:
            do {
                int alt23=3;
                int LA23_0 = input.LA(1);

                if ( (LA23_0==38) ) {
                    alt23=1;
                }
                else if ( (LA23_0==39) ) {
                    alt23=2;
                }


                switch (alt23) {
            	case 1 :
            	    // InternalRoboML.g:1982:4: ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) )
            	    {
            	    // InternalRoboML.g:1982:4: ( () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) ) )
            	    // InternalRoboML.g:1983:5: () otherlv_2= '>' ( (lv_rightExpr_3_0= ruleAdditiveExpression ) )
            	    {
            	    // InternalRoboML.g:1983:5: ()
            	    // InternalRoboML.g:1984:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getComparisonExpressionAccess().getSupOpLeftExprAction_1_0_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_2=(Token)match(input,38,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_2, grammarAccess.getComparisonExpressionAccess().getGreaterThanSignKeyword_1_0_1());
            	      				
            	    }
            	    // InternalRoboML.g:1994:5: ( (lv_rightExpr_3_0= ruleAdditiveExpression ) )
            	    // InternalRoboML.g:1995:6: (lv_rightExpr_3_0= ruleAdditiveExpression )
            	    {
            	    // InternalRoboML.g:1995:6: (lv_rightExpr_3_0= ruleAdditiveExpression )
            	    // InternalRoboML.g:1996:7: lv_rightExpr_3_0= ruleAdditiveExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getComparisonExpressionAccess().getRightExprAdditiveExpressionParserRuleCall_1_0_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_26);
            	    lv_rightExpr_3_0=ruleAdditiveExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2015:4: ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) )
            	    {
            	    // InternalRoboML.g:2015:4: ( () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) ) )
            	    // InternalRoboML.g:2016:5: () otherlv_5= '<' ( (lv_rightExpr_6_0= ruleAdditiveExpression ) )
            	    {
            	    // InternalRoboML.g:2016:5: ()
            	    // InternalRoboML.g:2017:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getComparisonExpressionAccess().getInfOpLeftExprAction_1_1_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_5=(Token)match(input,39,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_5, grammarAccess.getComparisonExpressionAccess().getLessThanSignKeyword_1_1_1());
            	      				
            	    }
            	    // InternalRoboML.g:2027:5: ( (lv_rightExpr_6_0= ruleAdditiveExpression ) )
            	    // InternalRoboML.g:2028:6: (lv_rightExpr_6_0= ruleAdditiveExpression )
            	    {
            	    // InternalRoboML.g:2028:6: (lv_rightExpr_6_0= ruleAdditiveExpression )
            	    // InternalRoboML.g:2029:7: lv_rightExpr_6_0= ruleAdditiveExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getComparisonExpressionAccess().getRightExprAdditiveExpressionParserRuleCall_1_1_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_26);
            	    lv_rightExpr_6_0=ruleAdditiveExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleComparisonExpression"


    // $ANTLR start "entryRuleAdditiveExpression"
    // InternalRoboML.g:2052:1: entryRuleAdditiveExpression returns [EObject current=null] : iv_ruleAdditiveExpression= ruleAdditiveExpression EOF ;
    public final EObject entryRuleAdditiveExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAdditiveExpression = null;


        try {
            // InternalRoboML.g:2052:59: (iv_ruleAdditiveExpression= ruleAdditiveExpression EOF )
            // InternalRoboML.g:2053:2: iv_ruleAdditiveExpression= ruleAdditiveExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getAdditiveExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleAdditiveExpression=ruleAdditiveExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleAdditiveExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2059:1: ruleAdditiveExpression returns [EObject current=null] : (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* ) ;
    public final EObject ruleAdditiveExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_MultiplicativeExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2065:2: ( (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* ) )
            // InternalRoboML.g:2066:2: (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* )
            {
            // InternalRoboML.g:2066:2: (this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )* )
            // InternalRoboML.g:2067:3: this_MultiplicativeExpression_0= ruleMultiplicativeExpression ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getMultiplicativeExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_27);
            this_MultiplicativeExpression_0=ruleMultiplicativeExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_MultiplicativeExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:2075:3: ( ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) ) | ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) ) )*
            loop24:
            do {
                int alt24=3;
                int LA24_0 = input.LA(1);

                if ( (LA24_0==40) ) {
                    alt24=1;
                }
                else if ( (LA24_0==41) ) {
                    alt24=2;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalRoboML.g:2076:4: ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) )
            	    {
            	    // InternalRoboML.g:2076:4: ( () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) ) )
            	    // InternalRoboML.g:2077:5: () otherlv_2= '+' ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) )
            	    {
            	    // InternalRoboML.g:2077:5: ()
            	    // InternalRoboML.g:2078:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getAdditiveExpressionAccess().getPlusOpLeftExprAction_1_0_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_2=(Token)match(input,40,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_2, grammarAccess.getAdditiveExpressionAccess().getPlusSignKeyword_1_0_1());
            	      				
            	    }
            	    // InternalRoboML.g:2088:5: ( (lv_rightExpr_3_0= ruleMultiplicativeExpression ) )
            	    // InternalRoboML.g:2089:6: (lv_rightExpr_3_0= ruleMultiplicativeExpression )
            	    {
            	    // InternalRoboML.g:2089:6: (lv_rightExpr_3_0= ruleMultiplicativeExpression )
            	    // InternalRoboML.g:2090:7: lv_rightExpr_3_0= ruleMultiplicativeExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getRightExprMultiplicativeExpressionParserRuleCall_1_0_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_27);
            	    lv_rightExpr_3_0=ruleMultiplicativeExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2109:4: ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) )
            	    {
            	    // InternalRoboML.g:2109:4: ( () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) ) )
            	    // InternalRoboML.g:2110:5: () otherlv_5= '-' ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) )
            	    {
            	    // InternalRoboML.g:2110:5: ()
            	    // InternalRoboML.g:2111:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getAdditiveExpressionAccess().getMinusOpLeftExprAction_1_1_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_5=(Token)match(input,41,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_5, grammarAccess.getAdditiveExpressionAccess().getHyphenMinusKeyword_1_1_1());
            	      				
            	    }
            	    // InternalRoboML.g:2121:5: ( (lv_rightExpr_6_0= ruleMultiplicativeExpression ) )
            	    // InternalRoboML.g:2122:6: (lv_rightExpr_6_0= ruleMultiplicativeExpression )
            	    {
            	    // InternalRoboML.g:2122:6: (lv_rightExpr_6_0= ruleMultiplicativeExpression )
            	    // InternalRoboML.g:2123:7: lv_rightExpr_6_0= ruleMultiplicativeExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getAdditiveExpressionAccess().getRightExprMultiplicativeExpressionParserRuleCall_1_1_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_27);
            	    lv_rightExpr_6_0=ruleMultiplicativeExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleAdditiveExpression"


    // $ANTLR start "entryRuleMultiplicativeExpression"
    // InternalRoboML.g:2146:1: entryRuleMultiplicativeExpression returns [EObject current=null] : iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF ;
    public final EObject entryRuleMultiplicativeExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMultiplicativeExpression = null;


        try {
            // InternalRoboML.g:2146:65: (iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF )
            // InternalRoboML.g:2147:2: iv_ruleMultiplicativeExpression= ruleMultiplicativeExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMultiplicativeExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMultiplicativeExpression=ruleMultiplicativeExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMultiplicativeExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2153:1: ruleMultiplicativeExpression returns [EObject current=null] : (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* ) ;
    public final EObject ruleMultiplicativeExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject this_AtomicExpression_0 = null;

        EObject lv_rightExpr_3_0 = null;

        EObject lv_rightExpr_6_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2159:2: ( (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* ) )
            // InternalRoboML.g:2160:2: (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* )
            {
            // InternalRoboML.g:2160:2: (this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )* )
            // InternalRoboML.g:2161:3: this_AtomicExpression_0= ruleAtomicExpression ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getAtomicExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_28);
            this_AtomicExpression_0=ruleAtomicExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_AtomicExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalRoboML.g:2169:3: ( ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) ) | ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) ) )*
            loop25:
            do {
                int alt25=3;
                int LA25_0 = input.LA(1);

                if ( (LA25_0==42) ) {
                    alt25=1;
                }
                else if ( (LA25_0==43) ) {
                    alt25=2;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalRoboML.g:2170:4: ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) )
            	    {
            	    // InternalRoboML.g:2170:4: ( () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) ) )
            	    // InternalRoboML.g:2171:5: () otherlv_2= '*' ( (lv_rightExpr_3_0= ruleAtomicExpression ) )
            	    {
            	    // InternalRoboML.g:2171:5: ()
            	    // InternalRoboML.g:2172:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getMultiplicativeExpressionAccess().getMultOpLeftExprAction_1_0_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_2=(Token)match(input,42,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_2, grammarAccess.getMultiplicativeExpressionAccess().getAsteriskKeyword_1_0_1());
            	      				
            	    }
            	    // InternalRoboML.g:2182:5: ( (lv_rightExpr_3_0= ruleAtomicExpression ) )
            	    // InternalRoboML.g:2183:6: (lv_rightExpr_3_0= ruleAtomicExpression )
            	    {
            	    // InternalRoboML.g:2183:6: (lv_rightExpr_3_0= ruleAtomicExpression )
            	    // InternalRoboML.g:2184:7: lv_rightExpr_3_0= ruleAtomicExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getRightExprAtomicExpressionParserRuleCall_1_0_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_28);
            	    lv_rightExpr_3_0=ruleAtomicExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;
            	case 2 :
            	    // InternalRoboML.g:2203:4: ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) )
            	    {
            	    // InternalRoboML.g:2203:4: ( () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) ) )
            	    // InternalRoboML.g:2204:5: () otherlv_5= '/' ( (lv_rightExpr_6_0= ruleAtomicExpression ) )
            	    {
            	    // InternalRoboML.g:2204:5: ()
            	    // InternalRoboML.g:2205:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getMultiplicativeExpressionAccess().getDivOpLeftExprAction_1_1_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    otherlv_5=(Token)match(input,43,FOLLOW_17); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_5, grammarAccess.getMultiplicativeExpressionAccess().getSolidusKeyword_1_1_1());
            	      				
            	    }
            	    // InternalRoboML.g:2215:5: ( (lv_rightExpr_6_0= ruleAtomicExpression ) )
            	    // InternalRoboML.g:2216:6: (lv_rightExpr_6_0= ruleAtomicExpression )
            	    {
            	    // InternalRoboML.g:2216:6: (lv_rightExpr_6_0= ruleAtomicExpression )
            	    // InternalRoboML.g:2217:7: lv_rightExpr_6_0= ruleAtomicExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      							newCompositeNode(grammarAccess.getMultiplicativeExpressionAccess().getRightExprAtomicExpressionParserRuleCall_1_1_2_0());
            	      						
            	    }
            	    pushFollow(FOLLOW_28);
            	    lv_rightExpr_6_0=ruleAtomicExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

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


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleMultiplicativeExpression"


    // $ANTLR start "entryRuleAtomicExpression"
    // InternalRoboML.g:2240:1: entryRuleAtomicExpression returns [EObject current=null] : iv_ruleAtomicExpression= ruleAtomicExpression EOF ;
    public final EObject entryRuleAtomicExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAtomicExpression = null;


        try {
            // InternalRoboML.g:2240:57: (iv_ruleAtomicExpression= ruleAtomicExpression EOF )
            // InternalRoboML.g:2241:2: iv_ruleAtomicExpression= ruleAtomicExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getAtomicExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleAtomicExpression=ruleAtomicExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleAtomicExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2247:1: ruleAtomicExpression returns [EObject current=null] : ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall ) | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter ) ;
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
            // InternalRoboML.g:2253:2: ( ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall ) | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter ) )
            // InternalRoboML.g:2254:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall ) | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )
            {
            // InternalRoboML.g:2254:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall ) | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )
            int alt26=7;
            alt26 = dfa26.predict(input);
            switch (alt26) {
                case 1 :
                    // InternalRoboML.g:2255:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    {
                    // InternalRoboML.g:2255:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    // InternalRoboML.g:2256:4: otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')'
                    {
                    otherlv_0=(Token)match(input,12,FOLLOW_17); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_0, grammarAccess.getAtomicExpressionAccess().getLeftParenthesisKeyword_0_0());
                      			
                    }
                    if ( state.backtracking==0 ) {

                      				newCompositeNode(grammarAccess.getAtomicExpressionAccess().getExpressionParserRuleCall_0_1());
                      			
                    }
                    pushFollow(FOLLOW_14);
                    this_Expression_1=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = this_Expression_1;
                      				afterParserOrEnumRuleCall();
                      			
                    }
                    otherlv_2=(Token)match(input,14,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getAtomicExpressionAccess().getRightParenthesisKeyword_0_2());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalRoboML.g:2274:3: this_NumberConst_3= ruleNumberConst
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getNumberConstParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_NumberConst_3=ruleNumberConst();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_NumberConst_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalRoboML.g:2283:3: this_BooleanConst_4= ruleBooleanConst
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getBooleanConstParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BooleanConst_4=ruleBooleanConst();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BooleanConst_4;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalRoboML.g:2292:3: ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall )
                    {
                    // InternalRoboML.g:2292:3: ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall )
                    // InternalRoboML.g:2293:4: ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall
                    {
                    if ( state.backtracking==0 ) {

                      				newCompositeNode(grammarAccess.getAtomicExpressionAccess().getFuncCallParserRuleCall_3());
                      			
                    }
                    pushFollow(FOLLOW_2);
                    this_FuncCall_5=ruleFuncCall();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = this_FuncCall_5;
                      				afterParserOrEnumRuleCall();
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalRoboML.g:2304:3: this_VarCallExpr_6= ruleVarCallExpr
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getVarCallExprParserRuleCall_4());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_VarCallExpr_6=ruleVarCallExpr();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_VarCallExpr_6;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 6 :
                    // InternalRoboML.g:2313:3: this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getObstacleDistanceGetterParserRuleCall_5());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_ObstacleDistanceGetter_7=ruleObstacleDistanceGetter();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_ObstacleDistanceGetter_7;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 7 :
                    // InternalRoboML.g:2322:3: this_TimeGetter_8= ruleTimeGetter
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getAtomicExpressionAccess().getTimeGetterParserRuleCall_6());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_TimeGetter_8=ruleTimeGetter();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_TimeGetter_8;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleAtomicExpression"


    // $ANTLR start "entryRuleObstacleDistanceGetter"
    // InternalRoboML.g:2334:1: entryRuleObstacleDistanceGetter returns [EObject current=null] : iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF ;
    public final EObject entryRuleObstacleDistanceGetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleObstacleDistanceGetter = null;


        try {
            // InternalRoboML.g:2334:63: (iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF )
            // InternalRoboML.g:2335:2: iv_ruleObstacleDistanceGetter= ruleObstacleDistanceGetter EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getObstacleDistanceGetterRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleObstacleDistanceGetter=ruleObstacleDistanceGetter();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleObstacleDistanceGetter; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2341:1: ruleObstacleDistanceGetter returns [EObject current=null] : (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) ) ;
    public final EObject ruleObstacleDistanceGetter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        EObject lv_distanceUnit_4_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2347:2: ( (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) ) )
            // InternalRoboML.g:2348:2: (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) )
            {
            // InternalRoboML.g:2348:2: (otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) ) )
            // InternalRoboML.g:2349:3: otherlv_0= 'getDistance' otherlv_1= '(' otherlv_2= ')' otherlv_3= 'in' ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            {
            otherlv_0=(Token)match(input,44,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getObstacleDistanceGetterAccess().getGetDistanceKeyword_0());
              		
            }
            otherlv_1=(Token)match(input,12,FOLLOW_14); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getObstacleDistanceGetterAccess().getLeftParenthesisKeyword_1());
              		
            }
            otherlv_2=(Token)match(input,14,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getObstacleDistanceGetterAccess().getRightParenthesisKeyword_2());
              		
            }
            otherlv_3=(Token)match(input,27,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getObstacleDistanceGetterAccess().getInKeyword_3());
              		
            }
            // InternalRoboML.g:2365:3: ( (lv_distanceUnit_4_0= ruleDistanceUnit ) )
            // InternalRoboML.g:2366:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            {
            // InternalRoboML.g:2366:4: (lv_distanceUnit_4_0= ruleDistanceUnit )
            // InternalRoboML.g:2367:5: lv_distanceUnit_4_0= ruleDistanceUnit
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getObstacleDistanceGetterAccess().getDistanceUnitDistanceUnitParserRuleCall_4_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_distanceUnit_4_0=ruleDistanceUnit();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleObstacleDistanceGetter"


    // $ANTLR start "entryRuleTimeGetter"
    // InternalRoboML.g:2388:1: entryRuleTimeGetter returns [EObject current=null] : iv_ruleTimeGetter= ruleTimeGetter EOF ;
    public final EObject entryRuleTimeGetter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTimeGetter = null;


        try {
            // InternalRoboML.g:2388:51: (iv_ruleTimeGetter= ruleTimeGetter EOF )
            // InternalRoboML.g:2389:2: iv_ruleTimeGetter= ruleTimeGetter EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getTimeGetterRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleTimeGetter=ruleTimeGetter();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleTimeGetter; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2395:1: ruleTimeGetter returns [EObject current=null] : ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' ) ;
    public final EObject ruleTimeGetter() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalRoboML.g:2401:2: ( ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' ) )
            // InternalRoboML.g:2402:2: ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' )
            {
            // InternalRoboML.g:2402:2: ( () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')' )
            // InternalRoboML.g:2403:3: () otherlv_1= 'getTimestamp' otherlv_2= '(' otherlv_3= ')'
            {
            // InternalRoboML.g:2403:3: ()
            // InternalRoboML.g:2404:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getTimeGetterAccess().getTimeGetterAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,45,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getTimeGetterAccess().getGetTimestampKeyword_1());
              		
            }
            otherlv_2=(Token)match(input,12,FOLLOW_14); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getTimeGetterAccess().getLeftParenthesisKeyword_2());
              		
            }
            otherlv_3=(Token)match(input,14,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getTimeGetterAccess().getRightParenthesisKeyword_3());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleTimeGetter"


    // $ANTLR start "entryRuleNumberConst"
    // InternalRoboML.g:2426:1: entryRuleNumberConst returns [EObject current=null] : iv_ruleNumberConst= ruleNumberConst EOF ;
    public final EObject entryRuleNumberConst() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNumberConst = null;


        try {
            // InternalRoboML.g:2426:52: (iv_ruleNumberConst= ruleNumberConst EOF )
            // InternalRoboML.g:2427:2: iv_ruleNumberConst= ruleNumberConst EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getNumberConstRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleNumberConst=ruleNumberConst();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleNumberConst; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2433:1: ruleNumberConst returns [EObject current=null] : ( (lv_value_0_0= ruleEInt ) ) ;
    public final EObject ruleNumberConst() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2439:2: ( ( (lv_value_0_0= ruleEInt ) ) )
            // InternalRoboML.g:2440:2: ( (lv_value_0_0= ruleEInt ) )
            {
            // InternalRoboML.g:2440:2: ( (lv_value_0_0= ruleEInt ) )
            // InternalRoboML.g:2441:3: (lv_value_0_0= ruleEInt )
            {
            // InternalRoboML.g:2441:3: (lv_value_0_0= ruleEInt )
            // InternalRoboML.g:2442:4: lv_value_0_0= ruleEInt
            {
            if ( state.backtracking==0 ) {

              				newCompositeNode(grammarAccess.getNumberConstAccess().getValueEIntParserRuleCall_0());
              			
            }
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleEInt();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleNumberConst"


    // $ANTLR start "entryRuleBooleanConst"
    // InternalRoboML.g:2462:1: entryRuleBooleanConst returns [EObject current=null] : iv_ruleBooleanConst= ruleBooleanConst EOF ;
    public final EObject entryRuleBooleanConst() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBooleanConst = null;


        try {
            // InternalRoboML.g:2462:53: (iv_ruleBooleanConst= ruleBooleanConst EOF )
            // InternalRoboML.g:2463:2: iv_ruleBooleanConst= ruleBooleanConst EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBooleanConstRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBooleanConst=ruleBooleanConst();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBooleanConst; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2469:1: ruleBooleanConst returns [EObject current=null] : ( (lv_value_0_0= ruleEBoolean ) ) ;
    public final EObject ruleBooleanConst() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalRoboML.g:2475:2: ( ( (lv_value_0_0= ruleEBoolean ) ) )
            // InternalRoboML.g:2476:2: ( (lv_value_0_0= ruleEBoolean ) )
            {
            // InternalRoboML.g:2476:2: ( (lv_value_0_0= ruleEBoolean ) )
            // InternalRoboML.g:2477:3: (lv_value_0_0= ruleEBoolean )
            {
            // InternalRoboML.g:2477:3: (lv_value_0_0= ruleEBoolean )
            // InternalRoboML.g:2478:4: lv_value_0_0= ruleEBoolean
            {
            if ( state.backtracking==0 ) {

              				newCompositeNode(grammarAccess.getBooleanConstAccess().getValueEBooleanParserRuleCall_0());
              			
            }
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleEBoolean();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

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


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleBooleanConst"


    // $ANTLR start "entryRuleEBoolean"
    // InternalRoboML.g:2498:1: entryRuleEBoolean returns [String current=null] : iv_ruleEBoolean= ruleEBoolean EOF ;
    public final String entryRuleEBoolean() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEBoolean = null;


        try {
            // InternalRoboML.g:2498:48: (iv_ruleEBoolean= ruleEBoolean EOF )
            // InternalRoboML.g:2499:2: iv_ruleEBoolean= ruleEBoolean EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEBooleanRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEBoolean=ruleEBoolean();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEBoolean.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2505:1: ruleEBoolean returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleEBoolean() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalRoboML.g:2511:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalRoboML.g:2512:2: (kw= 'true' | kw= 'false' )
            {
            // InternalRoboML.g:2512:2: (kw= 'true' | kw= 'false' )
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==46) ) {
                alt27=1;
            }
            else if ( (LA27_0==47) ) {
                alt27=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }
            switch (alt27) {
                case 1 :
                    // InternalRoboML.g:2513:3: kw= 'true'
                    {
                    kw=(Token)match(input,46,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getEBooleanAccess().getTrueKeyword_0());
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalRoboML.g:2519:3: kw= 'false'
                    {
                    kw=(Token)match(input,47,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getEBooleanAccess().getFalseKeyword_1());
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleEBoolean"


    // $ANTLR start "entryRuleEInt"
    // InternalRoboML.g:2528:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalRoboML.g:2528:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalRoboML.g:2529:2: iv_ruleEInt= ruleEInt EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEIntRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEInt.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2535:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2541:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalRoboML.g:2542:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalRoboML.g:2542:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalRoboML.g:2543:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalRoboML.g:2543:3: (kw= '-' )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==41) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalRoboML.g:2544:4: kw= '-'
                    {
                    kw=(Token)match(input,41,FOLLOW_29); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current.merge(kw);
                      				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                      			
                    }

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current.merge(this_INT_1);
              		
            }
            if ( state.backtracking==0 ) {

              			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleCentimeters"
    // InternalRoboML.g:2561:1: entryRuleCentimeters returns [EObject current=null] : iv_ruleCentimeters= ruleCentimeters EOF ;
    public final EObject entryRuleCentimeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCentimeters = null;


        try {
            // InternalRoboML.g:2561:52: (iv_ruleCentimeters= ruleCentimeters EOF )
            // InternalRoboML.g:2562:2: iv_ruleCentimeters= ruleCentimeters EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getCentimetersRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleCentimeters=ruleCentimeters();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleCentimeters; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2568:1: ruleCentimeters returns [EObject current=null] : ( () otherlv_1= 'cm' ) ;
    public final EObject ruleCentimeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2574:2: ( ( () otherlv_1= 'cm' ) )
            // InternalRoboML.g:2575:2: ( () otherlv_1= 'cm' )
            {
            // InternalRoboML.g:2575:2: ( () otherlv_1= 'cm' )
            // InternalRoboML.g:2576:3: () otherlv_1= 'cm'
            {
            // InternalRoboML.g:2576:3: ()
            // InternalRoboML.g:2577:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getCentimetersAccess().getCentimetersAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,48,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getCentimetersAccess().getCmKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleCentimeters"


    // $ANTLR start "entryRuleMeters"
    // InternalRoboML.g:2591:1: entryRuleMeters returns [EObject current=null] : iv_ruleMeters= ruleMeters EOF ;
    public final EObject entryRuleMeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMeters = null;


        try {
            // InternalRoboML.g:2591:47: (iv_ruleMeters= ruleMeters EOF )
            // InternalRoboML.g:2592:2: iv_ruleMeters= ruleMeters EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMetersRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMeters=ruleMeters();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMeters; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2598:1: ruleMeters returns [EObject current=null] : ( () otherlv_1= 'm' ) ;
    public final EObject ruleMeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2604:2: ( ( () otherlv_1= 'm' ) )
            // InternalRoboML.g:2605:2: ( () otherlv_1= 'm' )
            {
            // InternalRoboML.g:2605:2: ( () otherlv_1= 'm' )
            // InternalRoboML.g:2606:3: () otherlv_1= 'm'
            {
            // InternalRoboML.g:2606:3: ()
            // InternalRoboML.g:2607:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getMetersAccess().getMetersAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,49,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getMetersAccess().getMKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleMeters"


    // $ANTLR start "entryRuleMillimeters"
    // InternalRoboML.g:2621:1: entryRuleMillimeters returns [EObject current=null] : iv_ruleMillimeters= ruleMillimeters EOF ;
    public final EObject entryRuleMillimeters() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMillimeters = null;


        try {
            // InternalRoboML.g:2621:52: (iv_ruleMillimeters= ruleMillimeters EOF )
            // InternalRoboML.g:2622:2: iv_ruleMillimeters= ruleMillimeters EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMillimetersRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMillimeters=ruleMillimeters();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMillimeters; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2628:1: ruleMillimeters returns [EObject current=null] : ( () otherlv_1= 'mm' ) ;
    public final EObject ruleMillimeters() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2634:2: ( ( () otherlv_1= 'mm' ) )
            // InternalRoboML.g:2635:2: ( () otherlv_1= 'mm' )
            {
            // InternalRoboML.g:2635:2: ( () otherlv_1= 'mm' )
            // InternalRoboML.g:2636:3: () otherlv_1= 'mm'
            {
            // InternalRoboML.g:2636:3: ()
            // InternalRoboML.g:2637:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getMillimetersAccess().getMillimetersAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,50,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getMillimetersAccess().getMmKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleMillimeters"


    // $ANTLR start "entryRuleVoidType"
    // InternalRoboML.g:2651:1: entryRuleVoidType returns [EObject current=null] : iv_ruleVoidType= ruleVoidType EOF ;
    public final EObject entryRuleVoidType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleVoidType = null;


        try {
            // InternalRoboML.g:2651:49: (iv_ruleVoidType= ruleVoidType EOF )
            // InternalRoboML.g:2652:2: iv_ruleVoidType= ruleVoidType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getVoidTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleVoidType=ruleVoidType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleVoidType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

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
    // InternalRoboML.g:2658:1: ruleVoidType returns [EObject current=null] : ( () otherlv_1= 'void' ) ;
    public final EObject ruleVoidType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalRoboML.g:2664:2: ( ( () otherlv_1= 'void' ) )
            // InternalRoboML.g:2665:2: ( () otherlv_1= 'void' )
            {
            // InternalRoboML.g:2665:2: ( () otherlv_1= 'void' )
            // InternalRoboML.g:2666:3: () otherlv_1= 'void'
            {
            // InternalRoboML.g:2666:3: ()
            // InternalRoboML.g:2667:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getVoidTypeAccess().getVoidTypeAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,51,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getVoidTypeAccess().getVoidKeyword_1());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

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
    // $ANTLR end "ruleVoidType"

    // $ANTLR start synpred1_InternalRoboML
    public final void synpred1_InternalRoboML_fragment() throws RecognitionException {   
        // InternalRoboML.g:827:4: ( ( ruleExpression ) )
        // InternalRoboML.g:827:5: ( ruleExpression )
        {
        // InternalRoboML.g:827:5: ( ruleExpression )
        // InternalRoboML.g:828:5: ruleExpression
        {
        pushFollow(FOLLOW_2);
        ruleExpression();

        state._fsp--;
        if (state.failed) return ;

        }


        }
    }
    // $ANTLR end synpred1_InternalRoboML

    // $ANTLR start synpred2_InternalRoboML
    public final void synpred2_InternalRoboML_fragment() throws RecognitionException {   
        // InternalRoboML.g:2293:4: ( ruleFuncCall )
        // InternalRoboML.g:2293:5: ruleFuncCall
        {
        pushFollow(FOLLOW_2);
        ruleFuncCall();

        state._fsp--;
        if (state.failed) return ;

        }
    }
    // $ANTLR end synpred2_InternalRoboML

    // Delegated rules

    public final boolean synpred1_InternalRoboML() {
        state.backtracking++;
        int start = input.mark();
        try {
            synpred1_InternalRoboML_fragment(); // can never throw exception
        } catch (RecognitionException re) {
            System.err.println("impossible: "+re);
        }
        boolean success = !state.failed;
        input.rewind(start);
        state.backtracking--;
        state.failed=false;
        return success;
    }
    public final boolean synpred2_InternalRoboML() {
        state.backtracking++;
        int start = input.mark();
        try {
            synpred2_InternalRoboML_fragment(); // can never throw exception
        } catch (RecognitionException re) {
            System.err.println("impossible: "+re);
        }
        boolean success = !state.failed;
        input.rewind(start);
        state.backtracking--;
        state.failed=false;
        return success;
    }


    protected DFA3 dfa3 = new DFA3(this);
    protected DFA12 dfa12 = new DFA12(this);
    protected DFA26 dfa26 = new DFA26(this);
    static final String dfa_1s = "\20\uffff";
    static final String dfa_2s = "\1\4\2\uffff\2\14\13\uffff";
    static final String dfa_3s = "\1\41\2\uffff\2\26\13\uffff";
    static final String dfa_4s = "\1\uffff\1\1\1\2\2\uffff\1\4\1\5\1\6\1\7\1\10\1\11\1\12\1\13\1\14\1\15\1\3";
    static final String dfa_5s = "\20\uffff}>";
    static final String[] dfa_6s = {
            "\1\3\1\4\16\uffff\1\1\1\2\1\uffff\1\5\1\uffff\1\6\1\7\1\uffff\1\10\1\11\1\12\1\13\1\14\1\15",
            "",
            "",
            "\1\16\11\uffff\1\17",
            "\1\16\11\uffff\1\17",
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

    class DFA3 extends DFA {

        public DFA3(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 3;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "154:2: (this_Return_0= ruleReturn | this_VarDecl_1= ruleVarDecl | this_VarAssign_2= ruleVarAssign | this_If_3= ruleIf | this_Loop_4= ruleLoop | this_SpeedSetter_5= ruleSpeedSetter | this_Unclock_6= ruleUnclock | this_Clock_7= ruleClock | this_Right_8= ruleRight | this_Left_9= ruleLeft | this_Forward_10= ruleForward | this_Backward_11= ruleBackward | this_CallStmt_12= ruleCallStmt )";
        }
    }
    static final String dfa_7s = "\27\uffff";
    static final String dfa_8s = "\1\12\26\uffff";
    static final String dfa_9s = "\1\4\5\uffff\2\0\17\uffff";
    static final String dfa_10s = "\1\57\5\uffff\2\0\17\uffff";
    static final String dfa_11s = "\1\uffff\5\1\2\uffff\2\1\1\2\14\uffff";
    static final String dfa_12s = "\1\0\5\uffff\1\1\1\2\17\uffff}>";
    static final String[] dfa_13s = {
            "\1\6\1\7\1\3\5\uffff\1\1\3\uffff\1\12\3\uffff\2\12\1\uffff\1\12\1\uffff\2\12\1\uffff\6\12\7\uffff\1\2\2\uffff\1\10\1\11\1\4\1\5",
            "",
            "",
            "",
            "",
            "",
            "\1\uffff",
            "\1\uffff",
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
            "",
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

    class DFA12 extends DFA {

        public DFA12(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 12;
            this.eot = dfa_7;
            this.eof = dfa_8;
            this.min = dfa_9;
            this.max = dfa_10;
            this.accept = dfa_11;
            this.special = dfa_12;
            this.transition = dfa_13;
        }
        public String getDescription() {
            return "826:3: ( ( ( ruleExpression ) )=> (lv_expression_2_0= ruleExpression ) )?";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            TokenStream input = (TokenStream)_input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA12_0 = input.LA(1);

                         
                        int index12_0 = input.index();
                        input.rewind();
                        s = -1;
                        if ( (LA12_0==12) && (synpred1_InternalRoboML())) {s = 1;}

                        else if ( (LA12_0==41) && (synpred1_InternalRoboML())) {s = 2;}

                        else if ( (LA12_0==RULE_INT) && (synpred1_InternalRoboML())) {s = 3;}

                        else if ( (LA12_0==46) && (synpred1_InternalRoboML())) {s = 4;}

                        else if ( (LA12_0==47) && (synpred1_InternalRoboML())) {s = 5;}

                        else if ( (LA12_0==RULE_STRING) ) {s = 6;}

                        else if ( (LA12_0==RULE_ID) ) {s = 7;}

                        else if ( (LA12_0==44) && (synpred1_InternalRoboML())) {s = 8;}

                        else if ( (LA12_0==45) && (synpred1_InternalRoboML())) {s = 9;}

                        else if ( (LA12_0==EOF||LA12_0==16||(LA12_0>=20 && LA12_0<=21)||LA12_0==23||(LA12_0>=25 && LA12_0<=26)||(LA12_0>=28 && LA12_0<=33)) ) {s = 10;}

                         
                        input.seek(index12_0);
                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA12_6 = input.LA(1);

                         
                        int index12_6 = input.index();
                        input.rewind();
                        s = -1;
                        if ( (synpred1_InternalRoboML()) ) {s = 9;}

                        else if ( (true) ) {s = 10;}

                         
                        input.seek(index12_6);
                        if ( s>=0 ) return s;
                        break;
                    case 2 : 
                        int LA12_7 = input.LA(1);

                         
                        int index12_7 = input.index();
                        input.rewind();
                        s = -1;
                        if ( (synpred1_InternalRoboML()) ) {s = 9;}

                        else if ( (true) ) {s = 10;}

                         
                        input.seek(index12_7);
                        if ( s>=0 ) return s;
                        break;
            }
            if (state.backtracking>0) {state.failed=true; return -1;}
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 12, _s, input);
            error(nvae);
            throw nvae;
        }
    }
    static final String dfa_14s = "\12\uffff";
    static final String dfa_15s = "\4\uffff\2\11\4\uffff";
    static final String dfa_16s = "\1\4\3\uffff\2\4\4\uffff";
    static final String dfa_17s = "\1\57\3\uffff\2\53\4\uffff";
    static final String dfa_18s = "\1\uffff\1\1\1\2\1\3\2\uffff\1\6\1\7\1\4\1\5";
    static final String dfa_19s = "\4\uffff\1\1\1\0\4\uffff}>";
    static final String[] dfa_20s = {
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

    static final short[] dfa_14 = DFA.unpackEncodedString(dfa_14s);
    static final short[] dfa_15 = DFA.unpackEncodedString(dfa_15s);
    static final char[] dfa_16 = DFA.unpackEncodedStringToUnsignedChars(dfa_16s);
    static final char[] dfa_17 = DFA.unpackEncodedStringToUnsignedChars(dfa_17s);
    static final short[] dfa_18 = DFA.unpackEncodedString(dfa_18s);
    static final short[] dfa_19 = DFA.unpackEncodedString(dfa_19s);
    static final short[][] dfa_20 = unpackEncodedStringArray(dfa_20s);

    class DFA26 extends DFA {

        public DFA26(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 26;
            this.eot = dfa_14;
            this.eof = dfa_15;
            this.min = dfa_16;
            this.max = dfa_17;
            this.accept = dfa_18;
            this.special = dfa_19;
            this.transition = dfa_20;
        }
        public String getDescription() {
            return "2254:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | this_NumberConst_3= ruleNumberConst | this_BooleanConst_4= ruleBooleanConst | ( ( ruleFuncCall )=>this_FuncCall_5= ruleFuncCall ) | this_VarCallExpr_6= ruleVarCallExpr | this_ObstacleDistanceGetter_7= ruleObstacleDistanceGetter | this_TimeGetter_8= ruleTimeGetter )";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            TokenStream input = (TokenStream)_input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA26_5 = input.LA(1);

                         
                        int index26_5 = input.index();
                        input.rewind();
                        s = -1;
                        if ( (LA26_5==12) && (synpred2_InternalRoboML())) {s = 8;}

                        else if ( (LA26_5==EOF||(LA26_5>=RULE_STRING && LA26_5<=RULE_ID)||(LA26_5>=13 && LA26_5<=16)||(LA26_5>=20 && LA26_5<=21)||LA26_5==23||(LA26_5>=25 && LA26_5<=43)) ) {s = 9;}

                         
                        input.seek(index26_5);
                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA26_4 = input.LA(1);

                         
                        int index26_4 = input.index();
                        input.rewind();
                        s = -1;
                        if ( (LA26_4==12) && (synpred2_InternalRoboML())) {s = 8;}

                        else if ( (LA26_4==EOF||(LA26_4>=RULE_STRING && LA26_4<=RULE_ID)||(LA26_4>=13 && LA26_4<=16)||(LA26_4>=20 && LA26_4<=21)||LA26_4==23||(LA26_4>=25 && LA26_4<=43)) ) {s = 9;}

                         
                        input.seek(index26_4);
                        if ( s>=0 ) return s;
                        break;
            }
            if (state.backtracking>0) {state.failed=true; return -1;}
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 26, _s, input);
            error(nvae);
            throw nvae;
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
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000F203F6B01072L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000F203F6B01070L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000400000L});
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